package com.loginAuth.domain.model;

import java.util.Objects;
import java.util.UUID;

public record UsuarioId(UUID id) {
	
	public UsuarioId {
		Objects.requireNonNull(id , "ID Not Null !!!");
	}
	
	public UsuarioId() {
		this(UUID.randomUUID());
	}
}
