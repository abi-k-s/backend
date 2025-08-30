package com.newproject.aptiexbackend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.newproject.aptiexbackend.service.UserService;

@Configuration
public class DataLoader {
	@Bean
	CommandLineRunner initData(UserService userService) {
		return args -> {
			// create default admin if not present
			try {
				userService.findByUsernameOrThrow("admin");
			} catch (Exception e) {
				userService.createUser("admin", "admin@aptiex.com", "admin123", "ROLE_ADMIN");
			}
		};
	}
}