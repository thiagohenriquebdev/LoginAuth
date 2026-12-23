package com.loginAuth.infrastructure.web.http;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loginAuth.application.dto.request.LoginRequest;
import com.loginAuth.application.dto.request.RegisterRequest;
import com.loginAuth.application.dto.response.LoginResponse;
import com.loginAuth.application.dto.response.UserResponse;
import com.loginAuth.application.usecases.BuscarPorId;
import com.loginAuth.application.usecases.CadastrarUsuario;
import com.loginAuth.infrastructure.entity.UserEntity;
import com.loginAuth.infrastructure.web.security.TokenService;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/auth")
public class UserResource {
	
	private final AuthenticationManager authenticationManager;
	private final CadastrarUsuario cadastrarUsuario;
	private final BuscarPorId buscarPorId;
	private final TokenService tokenService;
	
	public UserResource(AuthenticationManager authenticationManager, CadastrarUsuario cadastrarUsuario,
			BuscarPorId buscarPorId, TokenService tokenService) {
		super();
		this.authenticationManager = authenticationManager;
		this.cadastrarUsuario = cadastrarUsuario;
		this.buscarPorId = buscarPorId;
		this.tokenService = tokenService;
	}

	@PostMapping ("/login")
	public ResponseEntity<LoginResponse> login (@RequestBody @Valid LoginRequest request) {
		
		var usernamePassword = new UsernamePasswordAuthenticationToken(request.username(),request.password());
		
		var auth = this.authenticationManager.authenticate(usernamePassword);
		
		var token = tokenService.generateToken(auth.getName());
		
		return ResponseEntity.ok(new LoginResponse(token));
	}
	
	@PostMapping ("/register")
	public ResponseEntity<UserResponse> cadastrar(@Valid @RequestBody RegisterRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(cadastrarUsuario.cadastrar(request));
	}

	@GetMapping("/buscar/{id}")
	public ResponseEntity<UserResponse> buscar(@PathVariable UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(buscarPorId.buscar(id));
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
