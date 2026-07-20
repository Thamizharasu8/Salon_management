package com.saloon.manage.Service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saloon.manage.Entity.Role;
import com.saloon.manage.Entity.User;
import com.saloon.manage.Repository.UserRepository;
import com.saloon.manage.Service.UserService;
@Service
public class UserServiceImpl implements UserService {
	
	  @Autowired
	    private UserRepository userRepository;

	    @Override
	    public User registerUser(User user) {
	        return userRepository.save(user);
	    }

	    @Override
	    public Optional<User> getUserByEmail(String email) {
	        return userRepository.findByEmail(email);
	    }

	    @Override
	    public List<User> getAllUsers() {
	        return userRepository.findAll();
	    }

	    @Override
	    public List<User> getUsersByRole(Role role) {
	        return userRepository.findByRole(role);
	    }

	    @Override
	    public User updateUser(Long id, User user) {
	        user.setId(id);
	        return userRepository.save(user);
	    }

	    @Override
	    public void deleteUser(Long id) {
	        userRepository.deleteById(id);
	    }

	    @Override
	    public Boolean existsByEmail(String email) {
	        return userRepository.existsByEmail(email);
	    }
}
