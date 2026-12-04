package com.example.demo.payload;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<APIResponse> ResourceNotFoundHandler(ResourceNotFoundException e) {
		APIResponse err = new APIResponse();
		err.setMessage(e.getMessage());
		err.setSuccess(false);
		return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
	}
}
