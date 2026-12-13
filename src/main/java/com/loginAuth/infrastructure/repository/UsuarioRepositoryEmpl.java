package com.loginAuth.infrastructure.repository;

import org.springframework.stereotype.Repository;

import com.loginAuth.domain.model.Usuario;
import com.loginAuth.domain.repository.UsuarioRepository;
import com.loginAuth.infrastructure.entity.UsuarioEntity;
import com.loginAuth.infrastructure.mapper.UsuarioMapper;

@Repository
public class UsuarioRepositoryEmpl  implements UsuarioRepository{

	private final UsuarioJpaRepository usuarioJpaRepository;
	private final UsuarioMapper usuarioMapper;

	public UsuarioRepositoryEmpl(UsuarioJpaRepository usuarioJpaRepository,UsuarioMapper usuarioMapper) {
		super();
		this.usuarioJpaRepository = usuarioJpaRepository;
		this.usuarioMapper=usuarioMapper;
	}
	
	@Override
	public Usuario salvar(Usuario obj) {
		
		UsuarioEntity validar = usuarioMapper.toEntity(obj);
		
		UsuarioEntity salvar = usuarioJpaRepository.save(validar);
		
		return usuarioMapper.toDomain(salvar);
		
		
		
	}
	
	
}
