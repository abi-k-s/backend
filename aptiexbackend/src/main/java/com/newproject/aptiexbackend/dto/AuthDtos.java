package com.newproject.aptiexbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthDtos {
	public static class RegisterRequest {
		@NotBlank
		@Size(min = 3, max = 100)
		public String username;
		@NotBlank
		@Email
		public String email;
		@NotBlank
		@Size(min = 6, max = 100)
		public String password;
	}

	public static class LoginRequest {
		@NotBlank
		public String username;
		@NotBlank
		public String password;
	}

	public static class TokenResponse {
		public String accessToken;
		public String refreshToken;

		public TokenResponse(String a, String r) {
			this.accessToken = a;
			this.refreshToken = r;
		}
	}

	public static class RefreshRequest {
		@NotBlank
		public String refreshToken;
	}
}
