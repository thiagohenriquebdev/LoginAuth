package com.loginAuth.application.dto.response;

import java.util.UUID;

import com.loginAuth.domain.enums.UserRole;
import com.loginAuth.domain.model.User;

public record UserResponse (
		UUID id,
		String nome,
		UserRole role){

	public static UserResponse from(User user) {
		
		return new UserResponse(
				user.getId().id(),
				user.getUsername(),
				user.getRole());
	}
	
}
