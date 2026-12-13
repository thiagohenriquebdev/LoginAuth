package com.loginAuth.application.security;

public interface PasswordHasher {

	String encode(String password);
	
	boolean matches(String rawPassword , String encodedPassword);
}
