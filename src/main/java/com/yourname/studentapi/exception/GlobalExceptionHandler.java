package com.yourname.studentapi.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleStudentNotFoundException(
	        StudentNotFoundException ex) {

	    Map<String, String> error = new HashMap<>();
	    error.put("message", ex.getMessage());

	    return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, String>> handleIllegalArgumentException(
	        IllegalArgumentException ex) {

	    Map<String, String> error = new HashMap<>();
	    error.put("message", ex.getMessage());

	    return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
}
