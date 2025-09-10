package com.sample.jdbc.demo_jdbc_app.conrtollers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.jdbc.demo_jdbc_app.service.DashboardService;

@RestController
public class DashboardController {
	
	@Autowired
	private DashboardService dashboardService;
	
	@GetMapping("/dashboard")
	public ResponseEntity<?> getDashboardData(){
		return ResponseEntity.ok(dashboardService.getDashboardData());
	}
	
}
