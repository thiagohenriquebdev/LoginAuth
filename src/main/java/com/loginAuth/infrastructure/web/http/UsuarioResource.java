package com.loginAuth.infrastructure.web.http;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loginAuth.application.dto.request.UsuarioRequest;
import com.loginAuth.application.dto.response.UsuarioResponse;
import com.loginAuth.application.usecases.usuario.CadastrarCliente;

@RestController
@RequestMapping ("/usuario")
public class UsuarioResource {
	
	private final CadastrarCliente cadastrarCliente;

	public UsuarioResource(CadastrarCliente cadastrarCliente) {
		super();
		this.cadastrarCliente = cadastrarCliente;
	}
	
	@PostMapping
	public ResponseEntity<UsuarioResponse> cadastra(@RequestBody UsuarioRequest usuarioRequest) {
		return ResponseEntity.ok().body(cadastrarCliente.cadastrar(usuarioRequest));
	}

}
