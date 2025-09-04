package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

	private final Map<Long, User> users = new HashMap<>();
	private final PasswordEncoder passwordEncoder;

	public UserService(PasswordEncoder passwordEncoder) {
		this.passwordEncoder = passwordEncoder;
	}
/*
	public void registerUser(User user) {
		// Encode the password before saving
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		users.put(user.getUsername(), user);
	}
*/

	public List<User> getAllUsers() {
		List<User> userList = new ArrayList<>();
		for (Map.Entry<Long, User> entry : users.entrySet()) {
			userList.add(entry.getValue());
		}
		return userList;
	}

	public User createUser(User user) {
		users.putIfAbsent(user.getId(), user);
		return user;
	}

	public User getUserById(long id) {
		return users.get(id);
	}

	public User updateUser(long id, User updatedUser) {
		User existingUser = users.get(id);
		if (existingUser != null) {
			existingUser.setEmail(updatedUser.getEmail());
			existingUser.setName(updatedUser.getName());
			users.put(id, existingUser);
		}
		return existingUser;
	}

	public void deleteUser(long id) {
		users.remove(id);
	}
}
