package com.sample.jdbc.demo_jdbc_app.conrtollers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.jdbc.demo_jdbc_app.models.User;
import com.sample.jdbc.demo_jdbc_app.service.CustomUserDetailsService;

@RestController
@RequestMapping("/user/controls")
public class UserManagementController {
	@Autowired
	CustomUserDetailsService customUserDetailsService;
	
	@DeleteMapping("/delete/{userName}")
	public ResponseEntity<?> deleteUserByUserName(@PathVariable String userName){
		try {
			if(customUserDetailsService.deleteUserByUsername(userName)) {
				return ResponseEntity.ok("User Deleted");
			}else {
				return ResponseEntity.status(500).body("Failed to delete user!");
			}
		}catch(UsernameNotFoundException ex) {
			return ResponseEntity.status(404).body(ex.getMessage());
		}catch(Exception ex) {
			return ResponseEntity.status(500).body("Internal server error");
		}
	}
	
	@PostMapping("/addUser")
	public ResponseEntity<?> createUser(@RequestBody User user){
		try {
			User newUser = customUserDetailsService.createUser(user);
			return ResponseEntity.ok(newUser);
		}catch(IllegalArgumentException ex) {
			return ResponseEntity.status(400).body(ex.getMessage());
		}catch(Exception ex) {
			return ResponseEntity.status(500).body(ex.getMessage());
		}
	}

}
