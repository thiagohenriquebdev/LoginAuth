package com.loginAuth.application.usecases;



import org.springframework.stereotype.Service;

import com.loginAuth.application.dto.request.UserRequest;
import com.loginAuth.application.dto.response.UserResponse;
import com.loginAuth.application.exception.ApplicationException;
import com.loginAuth.application.security.PasswordHasher;
import com.loginAuth.domain.model.User;
import com.loginAuth.domain.model.UserId;
import com.loginAuth.domain.repository.UserRepository;

@Service
public class CadastrarUsuario {
	
	private final UserRepository userRepository;
	private final PasswordHasher passwordHasher;

	
	public CadastrarUsuario(UserRepository userRepository, PasswordHasher passwordHasher) {
		super();
		this.userRepository = userRepository;
		this.passwordHasher = passwordHasher;
	}



	public UserResponse cadastrar(UserRequest request) {
		
		if (userRepository.findByNome(request.username()).isPresent()) {
			throw new ApplicationException("Nome Ja Cadastrado"); 
		}
		
		User user = new User(new UserId(),request.username(),passwordHasher.encode(request.password()));
		
		 userRepository.salvar(user);
		
		 return UserResponse.from(user);
	}
	
	
	

}
