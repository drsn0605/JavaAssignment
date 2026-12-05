package com.quickserve.payload;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse> ResourceNotFoundHandler(ResourceNotFoundException e) {
		ApiResponse err = new ApiResponse();
		err.setSuccess(false);
		err.setMessage(e.getMessage());
		return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
	}
	
	
	//This method catches validation errors from request bodies and turns them into a clear 400 Bad Request response.
	//For example, if your DTO has: @Min(value = 1, message = "Quantity must be at least 1") private Integer quantity;
	//and a request sends "quantity": 0, Spring reports a validation error. This handler formats that error using your ApiResponse class.
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse> handleValidationException(MethodArgumentNotValidException e) {
	    String message = e.getBindingResult()  //The exception contains the validation results. getBindingResult() retrieves them: which fields failed validation and the messages attached to those rules.
	            .getFieldErrors()    //Gets the errors for individual fields. For example, a failed @Min rule on quantity produces a field error for quantity.
	            .stream()      //This processes the field errors and takes the message from the first one. If quantity failed @Min, that message could be "Quantity must be at least 1".
	            .map(error -> error.getDefaultMessage())
	            .findFirst()
	            .orElse("Invalid request");     //If there are no field errors to read, this uses "Invalid request" as a fallback message.

	    ApiResponse err = new ApiResponse();
	    err.setSuccess(false);
	    err.setMessage(message);

	    return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);    //Returns that body with HTTP status 400. The client would receive something like:"success": false,  "message": "Quantity must be at least 1"
	}
	
	
	//The handler you added for MethodArgumentNotValidException handles DTO errors only; 
	//parameter validation may raise ConstraintViolationException
	
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiResponse> handleConstraintViolation(
	        ConstraintViolationException e) {

	    ApiResponse err = new ApiResponse();
	    err.setSuccess(false);
	    err.setMessage(e.getConstraintViolations()
	            .stream()
	            .findFirst()
	            .map(violation -> violation.getMessage())
	            .orElse("Invalid request"));

	    return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<ApiResponse> handleStatusException(
	        ResponseStatusException e) {

	    ApiResponse error = new ApiResponse();
	    error.setSuccess(false);
	    error.setMessage(e.getReason());

	    return new ResponseEntity<>(error, e.getStatusCode());
	}
	
}
