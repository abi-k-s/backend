package com.newproject.aptiexbackend.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.newproject.aptiexbackend.model.User;

public interface UserService extends UserDetailsService {
	User createUser(String username, String email, String rawPassword, String... roleNames);

	User findByUsernameOrThrow(String username);
}
