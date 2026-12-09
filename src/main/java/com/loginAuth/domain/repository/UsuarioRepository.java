package com.loginAuth.domain.repository;

import java.util.List;
import java.util.Optional;

import com.loginAuth.domain.model.Usuario;
import com.loginAuth.domain.model.UsuarioId;

public interface UsuarioRepository {

	
	List<Usuario> findAll();
	
	Optional<Usuario> findById(UsuarioId id);
	
	Usuario salvar(Usuario usuario);
	
	void remover(UsuarioId id);
}
