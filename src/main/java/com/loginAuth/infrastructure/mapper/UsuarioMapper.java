package com.loginAuth.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.loginAuth.domain.model.Usuario;
import com.loginAuth.domain.model.UsuarioId;
import com.loginAuth.infrastructure.entity.UsuarioEntity;

@Component
public class UsuarioMapper {

	public UsuarioEntity toEntity(Usuario usuario) {
		
		UsuarioEntity entity = new UsuarioEntity();
		
		
		entity.setId(usuario.getId().id());
		entity.setNome(usuario.getNome());
		entity.setPassword(usuario.getPassword());
		
		return entity;
	}
	
	public Usuario toDomain(UsuarioEntity entity) {
		
		return new Usuario(new UsuarioId(entity.getId()), entity.getNome(),entity.getPassword());
		
	}
	
	
}
