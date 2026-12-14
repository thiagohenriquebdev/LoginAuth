package com.loginAuth.infrastructure.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.loginAuth.infrastructure.entity.User;


@Repository
public interface UsuarioRepository extends CrudRepository<User, UUID> {
	
	Optional<User>findByUsername(String username);

}
