package com.loginAuth.infrastructure.web.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.loginAuth.infrastructure.exception.InfrastructureException;

@RestControllerAdvice
public class GlobalExceptionHandle {
	
	@ExceptionHandler(InfrastructureException.class)
	public ResponseEntity<String>infrastructure(InfrastructureException e) {
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(e.getMessage());
	}

}
