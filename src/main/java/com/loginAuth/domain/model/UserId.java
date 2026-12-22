package com.loginAuth.domain.model;

import java.util.Objects;
import java.util.UUID;

public record UserId(UUID id) {

	public UserId  {
		Objects.requireNonNull(id , "Not Null");
	}
	
	public UserId () {
		this(UUID.randomUUID());
	}
}
