//package com.mercedes_benz.alice.exceptions;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.web.context.request.WebRequest;
//import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
//
//import java.time.LocalDateTime;
//
//@Slf4j
//@RestControllerAdvice
//public class ApiExceptionHandler extends ResponseEntityExceptionHandler {
//
//	@ExceptionHandler(ResourceNotFoundException.class)
//	public ResponseEntity<ApiErrorDetails> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {
//		ApiErrorDetails errorDetails = new ApiErrorDetails(HttpStatus.NOT_FOUND.value(), ex.getMessage(), LocalDateTime.now(), request.getDescription(false));
//		return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
//	}
//
//	@ExceptionHandler(NullPointerException.class)
//	public final ResponseEntity<ApiErrorDetails> handleNullPointerException(NullPointerException ex, WebRequest request) {
//		ApiErrorDetails errorDetails = new ApiErrorDetails(HttpStatus.NOT_ACCEPTABLE.value(), ex.getMessage(), LocalDateTime.now(), request.getDescription(false));
//		return new ResponseEntity<>(errorDetails, HttpStatus.NOT_ACCEPTABLE);
//	}
//
//	@ExceptionHandler(RuntimeException.class)
//	public final ResponseEntity<ApiErrorDetails> handleRuntimeException(RuntimeException ex, WebRequest request) {
//		ApiErrorDetails errorDetails = new ApiErrorDetails(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage(), LocalDateTime.now(), request.getDescription(false));
//		return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
//	}
//
//}
