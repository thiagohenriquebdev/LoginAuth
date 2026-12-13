package com.loginAuth.application.usecases.usuario;

import org.springframework.stereotype.Service;

import com.loginAuth.application.dto.request.UsuarioRequest;
import com.loginAuth.application.dto.response.UsuarioResponse;
import com.loginAuth.application.security.PasswordHasher;
import com.loginAuth.domain.model.Usuario;
import com.loginAuth.domain.model.UsuarioId;
import com.loginAuth.domain.repository.UsuarioRepository;

@Service
public class CadastrarCliente {
	
	private final UsuarioRepository usuarioRepository;
	private final PasswordHasher passwordHasher;

	public CadastrarCliente(UsuarioRepository usuarioRepository, PasswordHasher passwordHasher) {
		super();
		this.usuarioRepository = usuarioRepository;
		this.passwordHasher = passwordHasher;
	}

	public UsuarioResponse cadastrar(UsuarioRequest obj) {	
		
		Usuario usuario = new Usuario(new UsuarioId(),obj.nome(),obj.password());
		
		//regra do negocio senha e login (nao receber parametros invalidos)
		usuario.validarCadastro(obj.nome(), obj.password());
		
		//senha hash
		String senhaHash =passwordHasher.encode(usuario.getPassword());
		
		//validao no obj
		Usuario salvar =  new Usuario(usuario.getId(),usuario.getNome(),senhaHash);
		
		usuarioRepository.salvar(salvar);
		
		return UsuarioResponse.from(salvar.getId().id(),salvar);
	}

}
