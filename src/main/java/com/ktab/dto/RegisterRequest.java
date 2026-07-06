package com.ktab.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
	@NotBlank(message = "Username cannot be empty")
	@Size(min = 3, max = 50)
	String username,
	
	@NotBlank(message = "Password cannot be empty")
	@Size(min = 6, message = "Password must be at least 6 characters")
	String password,
	
	@NotBlank(message = "Role cannot be empty")
	String role
) {}


