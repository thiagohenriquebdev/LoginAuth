package com.loginAuth.infrastructure.web.http;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loginAuth.application.dto.request.UserRequest;
import com.loginAuth.application.dto.response.UserResponse;
import com.loginAuth.application.usecases.BuscarPorId;
import com.loginAuth.application.usecases.CadastrarUsuario;
import com.loginAuth.infrastructure.entity.UserEntity;

import jakarta.validation.Valid;

@RestController
@RequestMapping (value = "/home")
public class UserResource {
	
	private final CadastrarUsuario cadastrarUsuario;
	private final BuscarPorId buscarPorId;
	
	
	
	public UserResource(CadastrarUsuario cadastrarUsuario, BuscarPorId buscarPorId) {
		super();
		this.cadastrarUsuario = cadastrarUsuario;
		this.buscarPorId = buscarPorId;
	}

	@GetMapping("/buscar/{id}")
	public ResponseEntity<UserResponse> buscar(@PathVariable UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(buscarPorId.buscar(id));
	}
	
	@PostMapping ("/usuarios")
	public ResponseEntity<UserResponse> cadastrar(@Valid @RequestBody UserRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(cadastrarUsuario.cadastrar(request));
	}


	@GetMapping
	public String helloWord(@AuthenticationPrincipal UserEntity userEntity) {
		return "Bem Vindo" + userEntity.getId();
	}
	

	@GetMapping ("/developer")
	@PreAuthorize("hasRole('DEVELOPER')")
	public String developerEndpoints() {
		return "Ola Developer";
	}
	
	

}
