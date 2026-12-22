package com.loginAuth.infrastructure.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loginAuth.infrastructure.entity.UserEntity;


public interface UsuarioJpaRepository extends JpaRepository<UserEntity, UUID> {
	
	Optional<UserEntity>findByUsername(String username);

}
