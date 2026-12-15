package com.loginAuth.infrastructure.web.http;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loginAuth.infrastructure.entity.User;

@RestController
@RequestMapping (value = "/home")
public class UserResource {
	
	@GetMapping
	public String helloWord(@AuthenticationPrincipal User user) {
		return "Bem Vindo" + user.getId();
	}
	

	@GetMapping ("/developer")
	@PreAuthorize("hasRole('DEVELOPER')")
	public String developerEndpoints() {
		return "Ola Developer";
	}

}
