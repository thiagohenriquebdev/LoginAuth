package com.loginAuth.infrastructure.entity;

import java.util.UUID;

import com.loginAuth.domain.enums.Grupo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "usuario")
public class UsuarioEntity {
	
	@Id
	private UUID id;
	
	
	private String nome;
	private String password;
	
	public UsuarioEntity() {
	}

	public UsuarioEntity(UUID id, String nome, String password, Grupo grupo) {
		this.id = id;
		this.nome = nome;
		this.password = password;
	}

	public UUID getId() {
		return id;
	}


	public void setId(UUID id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}


}



