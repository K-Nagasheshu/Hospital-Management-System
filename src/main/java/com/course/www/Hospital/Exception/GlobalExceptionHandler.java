package com.course.www.Hospital.Exception;

import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.course.www.Hospital.Main.UserNotFoundException;



@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(UserNotFoundException.class)
	public final ResponseEntity <Optional> handleAllExceptions(UserNotFoundException ex, WebRequest request) throws Exception {
		
		ErrorDetails er = new ErrorDetails(ex.getMessage());
		
		return new ResponseEntity(er,HttpStatus.BAD_REQUEST);
	}
	protected  ResponseEntity handleMethodArgumentNotValid(
			MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode Status,WebRequest request) {
		
		String message = ex.getBindingResult()
				.getFieldError()
				.getDefaultMessage();
		
		ErrorDetails er = new ErrorDetails(message);
		
		return new ResponseEntity(er,HttpStatus.NOT_FOUND);
		
	}
}
