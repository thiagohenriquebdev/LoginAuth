package com.loginAuth.domain.model;

import com.loginAuth.domain.enums.UserRole;

public class User {
	
	private UserId id;
	
	private String username;
	
	private String password;
	
	private UserRole role;

	
	public User(UserId id, String username, String password, UserRole role) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.role = role;
	}

	public User(String username, String password) {
		this(new UserId(),username, password ,UserRole.USER);
	}

	public UserId getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	public UserRole getRole() {
		return role;
	}	

}
