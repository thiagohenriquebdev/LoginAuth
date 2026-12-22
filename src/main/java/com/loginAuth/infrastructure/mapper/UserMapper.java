package com.loginAuth.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.loginAuth.domain.enums.Grupo;
import com.loginAuth.domain.model.User;
import com.loginAuth.domain.model.UserId;
import com.loginAuth.infrastructure.entity.UserEntity;

@Component
public class UserMapper {
	
	public UserEntity toEntity(User user) {
		
		UserEntity entity = new UserEntity();
		
		entity.setId(user.getId().id());
		entity.setUsername(user.getUsername());
		entity.setPassword(user.getPassword());
		entity.setGrupo(Grupo.DEVELOPER);
		
		return entity;
	}
	
	public User toDomain(UserEntity entity) {
		
		return new User(new UserId(entity.getId()),
				entity.getUsername(),
				entity.getPassword());
				
				
		
	}

}
