package com.ktab.dto;
public record AuthResponse(
	    String token, 
	    String username, 
	    String role,
	    Long id
	) {}