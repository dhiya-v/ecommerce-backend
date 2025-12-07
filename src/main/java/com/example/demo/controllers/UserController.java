package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.User;
import com.example.demo.service.UserService;
import com.example.demo.util.JwtUtil;

@RestController
@RequestMapping("/auth")
public class UserController {
	
	@Autowired
	private UserService service;
	
	@Autowired
    private JwtUtil jwtUtil;
	
	@PostMapping("/signup")
	public ResponseEntity<?> signUp(@RequestBody User user){
		service.register(user);
		return ResponseEntity.ok("user registered successfully");
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> logIn(@RequestBody User user){
		User saved=service.login(user.getUsername(),user.getPassword());
		
		if(saved==null)
		{
			return ResponseEntity.status(401).body("invalid credentials");
		}
		String token = jwtUtil.generateToken(saved.getUsername());
		return ResponseEntity.ok(token);
	}

}
