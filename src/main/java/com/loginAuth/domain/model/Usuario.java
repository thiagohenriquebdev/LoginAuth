package com.loginAuth.domain.model;


import com.loginAuth.domain.enums.Grupo;

public class Usuario {

	private UsuarioId id;
	private String nome;
	private String password;
	private Grupo grupo;

	public Usuario(UsuarioId id, String nome, String password, Grupo grupo) {
		this.id = id;
		this.nome = nome;
		this.password = password;
		this.grupo = grupo;
	}

	public UsuarioId getId() {
		return id;
	}

	public void setId(UsuarioId id) {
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

	public Grupo getGrupo() {
		return grupo;
	}

	public void setGrupo(Grupo grupo) {
		this.grupo = grupo;
	}
}
