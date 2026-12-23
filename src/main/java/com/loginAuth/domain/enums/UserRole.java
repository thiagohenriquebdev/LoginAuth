package com.loginAuth.domain.enums;

public enum UserRole {

	ADMIN ("admin"),
	DEVELOPER ("developer"),
	USER ("user");
	
	private String role;

	UserRole(String role) {
		this.role=role;
	}
	
	public String getRole() {
		return role;
	}
}



	
