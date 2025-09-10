package com.sample.jdbc.demo_jdbc_app.conrtollers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {
	@GetMapping("/test")
	public ResponseEntity<?> test(){
		return ResponseEntity.ok("Everything is working!!!");
	}
}
