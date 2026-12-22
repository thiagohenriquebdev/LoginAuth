package com.loginAuth.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.loginAuth.application.dto.response.UserResponse;
import com.loginAuth.application.exception.ApplicationException;
import com.loginAuth.domain.model.User;
import com.loginAuth.domain.model.UserId;
import com.loginAuth.domain.repository.UserRepository;

@Service
public class BuscarPorId {
	
	private final UserRepository userRepository;

	public BuscarPorId(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}
	
	public UserResponse buscar(UUID id) {
		
		User user = userRepository.findById(new UserId(id))
				.orElseThrow(() -> new ApplicationException("Usuario Não Encontrado"));
		
		return UserResponse.from(user);
		
	}

}
