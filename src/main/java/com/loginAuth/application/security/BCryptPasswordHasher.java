package com.loginAuth.application.security;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordHasher implements PasswordHasher {

	private final PasswordEncoder encoder;

	public BCryptPasswordHasher(PasswordEncoder encoder) {
		super();
		this.encoder = encoder;
	}
	
	@Override
	public String encode(String message) {
		return encoder.encode(message);
	}
	
	@Override
	public boolean matches(String rawPassword , String encodedPassword) {
		return encoder.matches(rawPassword, encodedPassword);
	}
	
	
}
