package com.loginAuth.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.loginAuth.domain.enums.UserRole;
import com.loginAuth.domain.model.User;
import com.loginAuth.domain.model.UserId;
import com.loginAuth.infrastructure.entity.UserEntity;

@Component
public class UserMapper {
	
	public UserEntity toEntity(User user) {
		
		return new UserEntity (
				user.getId().id(),
				user.getUsername(),
				user.getPassword(),
				user.getRole());
	}
	
	public User toDomain(UserEntity entity) {
		
		return new User(new UserId(entity.getId()),
				entity.getUsername(),
				entity.getPassword(),
				UserRole.USER);
				
				
		
	}

}
