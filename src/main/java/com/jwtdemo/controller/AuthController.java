package com.jwtdemo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwtdemo.dto.AuthRequest;
import com.jwtdemo.dto.AuthResponse;
import com.jwtdemo.util.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	public final AuthenticationManager authenticationManager;
	public final JwtUtil jwtutil;

	public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtutil) {
		this.authenticationManager = authenticationManager;
		this.jwtutil = jwtutil;
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody AuthRequest request){
		
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
							request.getUserName(),
							request.getPassword()
							)
					);
			System.out.println(request.getUserName());
			System.out.println(request.getPassword());
			if (authentication.isAuthenticated()) {
				String token = jwtutil.generateToken(request.getUserName(), "DONTKNOW");
				return ResponseEntity.ok(new AuthResponse("Success",request.getUserName(),token));
			}
			return ResponseEntity.ok(new AuthResponse("Success",request.getUserName(),""));
		} catch (AuthenticationException e) {
			e.printStackTrace();
		}
		
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body("Invalid credentials");
	}

}
