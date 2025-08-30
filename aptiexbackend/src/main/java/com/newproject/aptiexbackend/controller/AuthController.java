package com.newproject.aptiexbackend.controller;

import java.util.HashMap;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.newproject.aptiexbackend.dto.AuthDtos.LoginRequest;
import com.newproject.aptiexbackend.dto.AuthDtos.RefreshRequest;
import com.newproject.aptiexbackend.dto.AuthDtos.RegisterRequest;
import com.newproject.aptiexbackend.dto.AuthDtos.TokenResponse;
import com.newproject.aptiexbackend.security.JwtService;
import com.newproject.aptiexbackend.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final UserService userService;
	private final AuthenticationManager authManager;
	private final JwtService jwtService;

	public AuthController(UserService userService, AuthenticationManager authManager, JwtService jwtService) {
		this.userService = userService;
		this.authManager = authManager;
		this.jwtService = jwtService;
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@Validated @RequestBody RegisterRequest req) {
		var u = userService.createUser(req.username, req.email, req.password, "ROLE_USER");
		var claims = new HashMap<String, Object>();
		claims.put("roles", u.getRoles().stream().map(r -> r.getName()).toList());
		String access = jwtService.generateToken(u.getUsername(), claims);
		String refresh = jwtService.generateRefreshToken(u.getUsername());
		return ResponseEntity.ok(new TokenResponse(access, refresh));
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@Validated @RequestBody LoginRequest req) {
		Authentication auth = authManager
				.authenticate(new UsernamePasswordAuthenticationToken(req.username, req.password));
		UserDetails userDetails = (UserDetails) auth.getPrincipal();
		var user = userService.findByUsernameOrThrow(userDetails.getUsername());
		var claims = new HashMap<String, Object>();
		claims.put("roles", user.getRoles().stream().map(r -> r.getName()).toList());
		String access = jwtService.generateToken(userDetails.getUsername(), claims);
		String refresh = jwtService.generateRefreshToken(userDetails.getUsername());
		return ResponseEntity.ok(new TokenResponse(access, refresh));
	}

	@PostMapping("/refresh")
	public ResponseEntity<?> refresh(@Validated @RequestBody RefreshRequest req) {
		String username = jwtService.extractUsername(req.refreshToken);
		String access = jwtService.generateToken(username, new HashMap<>());
		String refresh = jwtService.generateRefreshToken(username);
		return ResponseEntity.ok(new TokenResponse(access, refresh));
	}
}
