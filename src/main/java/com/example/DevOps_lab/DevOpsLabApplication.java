package com.example.DevOps_lab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class DevOpsLabApplication {

	public static void main(String[] args) {
		SpringApplication.run(DevOpsLabApplication.class, args);
	}
	

	@GetMapping("/")
	public String home() {
		return "<h1> Welcome to the DevOps</h1>";
	}
	
	@GetMapping("/about")
	public String about() {
		return "<h1> Learning DevOps</h1>";		
	}	
}
