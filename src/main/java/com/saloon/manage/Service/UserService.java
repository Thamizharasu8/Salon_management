package com.saloon.manage.Service;

import java.util.List;
import java.util.Optional;

import com.saloon.manage.Entity.Role;
import com.saloon.manage.Entity.User;

public interface UserService {

    User registerUser(User user);
    Optional<User> getUserByEmail(String email);
    List<User> getAllUsers();
    List<User> getUsersByRole(Role role);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    Boolean existsByEmail(String email);

}
