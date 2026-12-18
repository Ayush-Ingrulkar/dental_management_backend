package com.example.dental_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dental_management.dto.LoginRequest;
import com.example.dental_management.dto.LoginResponse;
import com.example.dental_management.dto.SessionResponse;
import com.example.dental_management.service.AuthService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private final AuthService authService;
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
		LoginResponse response = authService.login(request);
		System.out.println("Email: " + request.getEmail());
		System.out.println("Password received: " +
		        (request.getPassword() != null && !request.getPassword().isBlank()));
		return ResponseEntity.ok(response);
	}

	@GetMapping("/me")
public ResponseEntity<SessionResponse> getCurrentUser(
        Authentication authentication) {

    JwtAuthenticationToken jwtAuth =
            (JwtAuthenticationToken) authentication;

    String email = jwtAuth.getToken().getSubject();

    List<String> roles =
            jwtAuth.getToken().getClaimAsStringList("roles");

    long expiresAt =
            jwtAuth.getToken().getExpiresAt().toEpochMilli();

    SessionResponse response =
            new SessionResponse(email, roles, expiresAt);

    return ResponseEntity.ok(response);
}
}
