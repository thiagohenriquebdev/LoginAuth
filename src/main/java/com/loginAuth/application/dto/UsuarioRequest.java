package com.loginAuth.application.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.loginAuth.domain.enums.Grupo;

public record UsuarioRequest(@JsonProperty("username") String username,
			 @JsonProperty("password") String password,
			 @JsonProperty("grupo") Grupo grupo) {

}
