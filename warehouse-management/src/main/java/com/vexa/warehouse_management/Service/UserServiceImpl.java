package com.vexa.warehouse_management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vexa.warehouse_management.Model.User;
import com.vexa.warehouse_management.Repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repository;

 // In UserServiceImpl.java
    @Override
    public User addUser(User user) {
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new IllegalArgumentException("Username must not be null or blank");
        }
        return repository.save(user);
    }

    /*@Override
    public List<User> getUsersByRole(User.Role role) {
        return repository.findByRole(role)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }*/
    
    @Override
    public List<User> getUsersByRole(User.Role role) {
        List<User> users = repository.findByRole(role);
        	if(users.isEmpty()) {
                throw new RuntimeException("Users not found with role: " + role);
        	}
        return users;
    }

    @Override
    public User updateUser(String username, User user) {
        User existing = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));

        existing.setName(user.getName());
        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());
        existing.setPassword(user.getPassword());
        existing.setRole(user.getRole());

        return repository.save(existing);
    }

    @Override
    public User deleteUser(String username) {
        User existing = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        repository.delete(existing);
        return existing;
    }

	@Override
	public User getUserByUsername(String username) {
		// TODO Auto-generated method stub
		User existing = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        
		return existing;
	}
}
