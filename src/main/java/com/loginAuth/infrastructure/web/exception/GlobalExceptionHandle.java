package com.loginAuth.infrastructure.web.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.loginAuth.application.exception.ApplicationException;
import com.loginAuth.domain.exception.DomainException;
import com.loginAuth.infrastructure.exception.InfrastructureException;

@RestControllerAdvice
public class GlobalExceptionHandle {
	
	
	@ExceptionHandler(ApplicationException.class)
	public ResponseEntity<String>application(ApplicationException e) {
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	}
	
	
	@ExceptionHandler(DomainException.class)
	public ResponseEntity<String>domain(DomainException e) {
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	}
	
	@ExceptionHandler(InfrastructureException.class)
	public ResponseEntity<String>infrastructure(InfrastructureException e) {
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(e.getMessage());
	}
	


}
