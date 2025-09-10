package com.sample.jdbc.demo_jdbc_app.service;

import java.util.Collections;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sample.jdbc.demo_jdbc_app.models.User;
import com.sample.jdbc.demo_jdbc_app.repository.UserRepository;

@Service
public class CustomUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		User user = userRepository.findByUsername(userName)
				.orElseThrow(() -> new UsernameNotFoundException("User with username " + userName + " not found!"));
		return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
				Collections.singleton(() -> "ROLE" + user.getRole()));

	}

	public boolean deleteUserByUsername(String userName) {
		var user = userRepository.findByUsername(userName)
				.orElseThrow(() -> new UsernameNotFoundException("Username : " + userName + " not found"));
		long userId = user.getId();
		userRepository.deleteById(userId);
		return true;
	}

	public User createUser(User user) {
		
		Optional<User> currentUser = userRepository.findByUsername(user.getUsername());
		if (currentUser.isPresent()) {
			throw new IllegalArgumentException("Username Already Exists");
		}
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}
}
