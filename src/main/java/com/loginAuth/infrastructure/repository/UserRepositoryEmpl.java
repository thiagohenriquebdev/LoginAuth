package com.loginAuth.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.loginAuth.domain.model.User;
import com.loginAuth.domain.model.UserId;
import com.loginAuth.domain.repository.UserRepository;
import com.loginAuth.infrastructure.entity.UserEntity;
import com.loginAuth.infrastructure.mapper.UserMapper;

@Repository
public class UserRepositoryEmpl implements UserRepository{
	
	private final UsuarioJpaRepository usuarioJpaRepository;
	private final UserMapper userMapper;

	
	public UserRepositoryEmpl(UsuarioJpaRepository usuarioJpaRepository, UserMapper userMapper) {
		super();
		this.usuarioJpaRepository = usuarioJpaRepository;
		this.userMapper = userMapper;
	}
	
	@Override
	public List<User> findAll() {
		return usuarioJpaRepository
				.findAll()
				.stream()
				.map(userMapper::toDomain)
				.toList();
	}

	
	@Override
	public Optional<User> findById(UserId id) {
		
		return usuarioJpaRepository
				.findById(id.id()).map(userMapper::toDomain);

	}
	
	@Override
	public User salvar(User user) {
		
		UserEntity entity = userMapper.toEntity(user);
		
		UserEntity salvar = usuarioJpaRepository.save(entity);
		
		return userMapper.toDomain(salvar);
		
	}
	
	@Override
	public Optional<User> findByusername(String nome) {
		return usuarioJpaRepository.findByusername(nome).map(userMapper::toDomain);
				
	}

}
