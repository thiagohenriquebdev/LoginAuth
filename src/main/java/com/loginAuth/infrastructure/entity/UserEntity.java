package com.loginAuth.infrastructure.entity;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.loginAuth.domain.enums.UserRole;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "usuario")
public class UserEntity implements UserDetails {
	private static final long serialVersionUID = 1L;

	@Id
	private UUID id;
	
	@Column(unique = true , nullable = false)
	private String username;
	@Column(nullable = false)
	private String password;
	
	@Enumerated(EnumType.STRING)
	private UserRole userRole;
	
	public UserEntity() {
	}

	public UserEntity(UUID id, String username, String password, UserRole userRole) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.userRole=userRole;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public @Nullable String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserRole getGrupo() {
		return userRole;
	}

	public void setGrupo(UserRole userRole) {
		this.userRole = userRole;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		if (this.userRole ==UserRole.ADMIN)
			return List.of(new SimpleGrantedAuthority("ROLE_ADMIN") , new SimpleGrantedAuthority("ROLE_DEVELOPER"));
		
		
		return List.of(new SimpleGrantedAuthority("ROLE_"+ userRole.name()));
	}
	
	
	
	


}



