package com.loginAuth.domain.repository;

import java.util.Optional;

import com.loginAuth.domain.model.User;
import com.loginAuth.domain.model.UserId;

public interface UserRepository {

	Optional<User> findByNome(String username);
	User salvar(User user);
	
	Optional<User> findById(UserId id);
}
