package com.example.RCK_BackEnd.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RCK_BackEnd.dto.AuthResponse;
import com.example.RCK_BackEnd.dto.LoginRequest;
import com.example.RCK_BackEnd.entity.AdminUser;
import com.example.RCK_BackEnd.repository.AdminUserRepository;
import com.example.RCK_BackEnd.security.JwtUtil;

import jakarta.annotation.PostConstruct;
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {
	
	private final AdminUserRepository adminRepo;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	
	
	public AuthController(AdminUserRepository adminRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.adminRepo = adminRepo;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}
	
	//Automatically creates your default Admin login on first startup
	@PostConstruct
	public void initDefaultAdmin() {
		if(adminRepo.count() == 0) {
			adminRepo.save(new AdminUser("admin", passwordEncoder.encode("RCK@2026")));
			System.out.println("✅ Default Admin Created -> Username: admin | Password: RCK@2026");
		}
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request) {
		AdminUser admin = adminRepo.findByUsername(request.getUsername()).orElse(null);
		
		if(admin != null && passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
			String token = jwtUtil.generateToken(admin.getUsername());
			return ResponseEntity.ok(new AuthResponse(token, admin.getUsername()));
		}
		
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Username or Password");
	}

}
