package com.example.javamati_backend.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.javamati_backend.auth.AuthService;

@RestController
@RequestMapping("/api")
public class UserController {

	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody User user) {
		return ResponseEntity.ok(authService.register(user.getUsername(), user.getEmail(), user.getPassword()));
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody User user) {
		String token = authService.login(user.getUsername(), user.getPassword());
		return ResponseEntity.ok(token);
	}
}