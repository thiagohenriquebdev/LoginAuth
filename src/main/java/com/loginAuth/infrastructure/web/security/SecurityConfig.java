package com.loginAuth.infrastructure.web.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.loginAuth.domain.enums.Grupo;
import com.loginAuth.infrastructure.entity.User;
import com.loginAuth.infrastructure.repository.UsuarioRepository;

@EnableWebSecurity
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http,
			RestUsernamePasswordAuthenticationFilter restUsernamePasswordAuthenticationFilter) throws Exception {
		http

				.csrf(AbstractHttpConfigurer::disable)

				.securityContext(context -> context.requireExplicitSave(false))

				.authorizeHttpRequests(auth -> auth.requestMatchers("/auth/login", "/error").permitAll() // url filtro
						.anyRequest().authenticated())
				.addFilterAt(restUsernamePasswordAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	CommandLineRunner initDatabase(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
		return String -> {
			if (repository.count() == 0) {
				User developer = new User();

				developer.setUsername("thiago");
				developer.setPassword(passwordEncoder.encode("teste"));
				developer.setGrupo(Grupo.DEVELOPER);

				repository.save(developer);
			}
		};
	}

	// Desligar Registro automatico
	@Bean
	FilterRegistrationBean<RestUsernamePasswordAuthenticationFilter> desligarRegistroAut(
			RestUsernamePasswordAuthenticationFilter filtro) {
		var registro = new FilterRegistrationBean<>(filtro);
		registro.setEnabled(false);
		return registro;
	}

}
