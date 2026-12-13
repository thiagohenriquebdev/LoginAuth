package com.loginAuth.application.dto.response;

import java.util.UUID;

import com.loginAuth.domain.model.Usuario;

public record UsuarioResponse (UUID id,String nome ){

	public static UsuarioResponse from(UUID id,Usuario usuario) {
		
		return new UsuarioResponse(usuario.getId().id(),usuario.getNome());
	}
}
