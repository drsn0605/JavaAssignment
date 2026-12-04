package com.example.demo.payload;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse> ResourceNotFoundExceptionHandler(ResourceNotFoundException e) {
//		e.getMessage();
		ApiResponse err = new ApiResponse();
		err.setSuccess(false);
		err.setMessage(e.getMessage());
		return new ResponseEntity<>(err , HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ApiResponse> DuplicateResourceExceptionHandler(DuplicateResourceException e) {
		ApiResponse err = new ApiResponse();
		err.setSuccess(false);
		err.setMessage(e.getMessage());
		return new ResponseEntity<>(err, HttpStatus.CONFLICT);
	}
}
