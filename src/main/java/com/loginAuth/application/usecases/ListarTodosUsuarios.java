package com.loginAuth.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.loginAuth.application.dto.response.UserResponse;
import com.loginAuth.domain.repository.UserRepository;

@Service
public class ListarTodosUsuarios {
	
	private final UserRepository userRepository;

	public ListarTodosUsuarios(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}
	
	public List<UserResponse> listar() {
		
		return userRepository.findAll().stream().map(UserResponse::from).toList();
	}

}
