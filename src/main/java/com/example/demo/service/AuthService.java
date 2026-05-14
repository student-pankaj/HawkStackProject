package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;

import jakarta.validation.Valid;

@Service
public class AuthService {

	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	public AuthResponse register(RegisterRequest request) {
		if (userRepo.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email is already registeres..");
		}
		
		User user = new User();
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole("USER");
		
		userRepo.save(user);
		
		String token = jwtUtil.generateToken(user.getEmail());
		return new AuthResponse(token, " Registration Succesful!..");		
		
	}
	
	public AuthResponse login(LoginRequest request) {
		User user = userRepo.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("User not found"));
		
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid Password..");
		}
		
		String token = jwtUtil.generateToken(user.getEmail());
		return new AuthResponse(token, "Login successfull..");
	}


	
}
