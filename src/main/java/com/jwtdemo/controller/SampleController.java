package com.jwtdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {

	@GetMapping("/")
	public String getGreeting() {
		return "welcome";
	}

	@GetMapping("/hello")
	public String getGreetingHello() {
		return "welcome and hello";
	}

	@GetMapping("/secure")
	public String secure() {
		return "Secure API";
	}

	@GetMapping("/user")
	public String user() {
		return "User API";
	}

	@GetMapping("/admin")
	public String admin() {
		return "Admin API";
	}

	@GetMapping("/manager")
	public String manager() {
		return "Manager API";
	}

	@GetMapping("/read")
	public String read() {
		return "Read API";
	}

}

