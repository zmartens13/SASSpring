package com.nash.SAS.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class UnavailableCheckoutException extends RuntimeException {

	public UnavailableCheckoutException(String message) {
		super(message);
	}
}
