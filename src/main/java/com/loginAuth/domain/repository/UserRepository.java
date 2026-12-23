package com.loginAuth.domain.repository;

import java.util.List;
import java.util.Optional;

import com.loginAuth.domain.model.User;
import com.loginAuth.domain.model.UserId;

public interface UserRepository {
	
	List<User> findAll();

	Optional<User> findByusername(String username);
	
	User salvar(User user);
	
	Optional<User> findById(UserId id);
}
