package com.example.demo.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Role;
import com.example.demo.model.UserModel;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;

@Service
public class UserServiceimpl implements UserService{
	
	@Autowired
	UserRepository userRepository;

	@Override
	public UserModel createUser(UserModel userModel) {
		Optional<UserModel> existingUser = userRepository.findByName(userModel.getName());

	    if (existingUser.isPresent()) {
	        throw new RuntimeException("User already exists");
	    }

	    return userRepository.save(userModel);
	}

		@Override
		public UserModel validateUser(UserModel user) {
		    System.out.println("Trying login for: " + user.getEmail());

		    UserModel foundUser = userRepository.findByEmailAndPassword(user.getEmail(), user.getPassword());
		    if (foundUser == null) {
		        System.out.println("Login failed for: " + user.getEmail());
		    } else {
		        System.out.println("Login successful for: " + foundUser.getName());
		    }

		    return foundUser;
		}

	}

	

	
