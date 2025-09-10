package com.sample.jdbc.demo_jdbc_app.conrtollers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.jdbc.demo_jdbc_app.models.AuthRequest;
import com.sample.jdbc.demo_jdbc_app.models.AuthResponse;
import com.sample.jdbc.demo_jdbc_app.security.JwtUtil;
import com.sample.jdbc.demo_jdbc_app.service.CustomUserDetailsService;

@RestController
@RequestMapping("/api/auth")
public class UserAuthController {
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	
	@PostMapping("/login")
	public ResponseEntity<?> authenticateUser(@RequestBody AuthRequest authRequest){
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
		UserDetails userDetails = customUserDetailsService.loadUserByUsername(authRequest.getUsername());
		String jwt = jwtUtil.generateToken(userDetails.getUsername());
		return ResponseEntity.ok(new AuthResponse(jwt));
	}
}
