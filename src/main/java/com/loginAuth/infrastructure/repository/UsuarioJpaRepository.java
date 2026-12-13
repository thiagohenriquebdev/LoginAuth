package com.loginAuth.infrastructure.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loginAuth.domain.model.Usuario;
import com.loginAuth.infrastructure.entity.UsuarioEntity;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, UUID>{
}
