package com.loginAuth.infrastructure.web.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.loginAuth.infrastructure.repository.UsuarioJpaRepository;

@Service
public class JpaUserDatailsService implements UserDetailsService{

	private final UsuarioJpaRepository usuarioJpaRepository;
	
	public JpaUserDatailsService(UsuarioJpaRepository usuarioJpaRepository) {
		
		this.usuarioJpaRepository = usuarioJpaRepository;
	}



	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return usuarioJpaRepository.findByusername(username)
				.orElseThrow(() -> new UsernameNotFoundException(username));
	}

}
