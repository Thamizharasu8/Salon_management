package com.saloon.manage.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saloon.manage.Entity.Role;
import com.saloon.manage.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	 // Find user by email (for login)
    Optional<User> findByEmail(String email);

    // Check if email already exists (for registration)
    Boolean existsByEmail(String email);

    // Find all users by role
    List<User> findByRole(Role role);

    // Find all active users
    List<User> findByIsActive(Boolean isActive);
}
