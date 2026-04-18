package com.vexa.warehouse_management.Service;

import java.util.List;
import com.vexa.warehouse_management.Model.User;

public interface UserService {
	
	User addUser(User user);
	
	List<User> getUsersByRole(User.Role role);
	
	User updateUser(String username,User user);
	
	User deleteUser(String username);
	User getUserByUsername(String username);
}