package com.loginAuth.infrastructure.web.security;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.loginAuth.application.security.PasswordHasher;

@Component
public class BCryptPasswordHasher implements PasswordHasher {
	
	private final PasswordEncoder passwordEncoder;

	public BCryptPasswordHasher(PasswordEncoder passwordEncoder) {
		super();
		this.passwordEncoder = passwordEncoder;
	}
	
	@Override
	public String encode (String rawPassword) {
		return passwordEncoder.encode(rawPassword);
	}

	
}
