package com.loginAuth.domain.model;


import com.loginAuth.domain.exception.DomainException;

public class Usuario {

	private UsuarioId id;
	private String nome;
	private String password;

	public Usuario() {
	}
	
	public Usuario(UsuarioId id, String nome, String password) {
		this.id = id;
		this.nome = nome;
		this.password = password;
	}
	
	public Usuario( String nome, String password) {
		this(new UsuarioId(), nome, password);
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
	
	public void validarCadastro(String nome , String password) {
		if (nome == null || nome.isBlank()) throw new DomainException("Email ou Login Formato Invalido");
		if (password == null || password.isBlank()) throw new DomainException("Senha no formato Invalido");
		
		this.nome=nome;
		this.password=password;
	}
	
}
