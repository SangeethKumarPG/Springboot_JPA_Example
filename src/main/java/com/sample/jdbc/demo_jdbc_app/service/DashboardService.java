package com.sample.jdbc.demo_jdbc_app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.sample.jdbc.demo_jdbc_app.models.Dashboard;
import com.sample.jdbc.demo_jdbc_app.models.User;
import com.sample.jdbc.demo_jdbc_app.repository.UserRepository;

@Service
public class DashboardService {
	
	@Autowired
	private UserRepository userRepository;
	
	public Dashboard getDashboardData() {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userName;
		if(principal instanceof UserDetails) {
			userName = ((UserDetails) principal).getUsername();
		}else {
			userName = principal.toString();
		}
		
		User user = userRepository.findByUsername(userName).orElseThrow(()-> new RuntimeException("User not found"));
		
		return new Dashboard("Welcome "+user.getUsername(), "You are : "+user.getRole());
	}
}
