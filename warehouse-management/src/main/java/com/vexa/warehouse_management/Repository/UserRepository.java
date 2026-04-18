package com.vexa.warehouse_management.Repository;

import com.vexa.warehouse_management.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (used in login)
    Optional<User> findByEmail(String email);
    
    Optional<User> findByUsername(String username);

    // Find users by role (ADMIN / CLIENT / STAFF)
    List<User> findByRole(User.Role role);
}