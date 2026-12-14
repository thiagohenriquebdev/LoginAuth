package com.loginAuth.infrastructure.web.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.loginAuth.infrastructure.repository.UsuarioRepository;

@Service
public class JpaUserDatailsService implements UserDetailsService{

	private final UsuarioRepository usuarioRepository;
	
	public JpaUserDatailsService(UsuarioRepository usuarioRepository) {
		super();
		this.usuarioRepository = usuarioRepository;
	}



	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return usuarioRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException(username));
	}

}
