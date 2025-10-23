package com.nash.SAS.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Global exception handlers for custom library exceptions This class
 * standardizes custom error responses and ensures consistent HTTP codes are
 * returned
 * 
 * @author Nash
 *
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
	    ErrorResponse error = new ErrorResponse(
	        HttpStatus.NOT_FOUND.value(),
	        HttpStatus.NOT_FOUND.getReasonPhrase(),
	        ex.getMessage()
	    );
	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	@ExceptionHandler(UnavailableCheckoutException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ResponseEntity<ErrorResponse> handleUnavailableCheckout(UnavailableCheckoutException ex) {
		ErrorResponse error = new ErrorResponse(
		        HttpStatus.CONFLICT.value(),
		        HttpStatus.CONFLICT.getReasonPhrase(),
		        ex.getMessage()
		    );
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}

	@ExceptionHandler(IllegalStateException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleIllegalState(IllegalStateException ex) {
		ErrorResponse error = new ErrorResponse(
		        HttpStatus.BAD_REQUEST.value(),
		        HttpStatus.BAD_REQUEST.getReasonPhrase(),
		        ex.getMessage()
		    );
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

}
