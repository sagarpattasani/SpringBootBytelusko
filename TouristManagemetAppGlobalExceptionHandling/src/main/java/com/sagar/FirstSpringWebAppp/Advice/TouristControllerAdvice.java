package com.sagar.FirstSpringWebAppp.Advice;

import java.time.LocalTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sagar.FirstSpringWebAppp.service.exception.TouristNotFoundException;

@RestControllerAdvice//all errors of controller com here its is handle 
public class TouristControllerAdvice {

	
	@ExceptionHandler(TouristNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleTouristException(TouristNotFoundException  tnf){
		
		
		ErrorDetails error=new ErrorDetails("404 not found " ,tnf.getMessage(),LocalTime.now());
		
		
		return new ResponseEntity<ErrorDetails> (error,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails> handleException(Exception  e){
		
		
		ErrorDetails error=new ErrorDetails(" Internal server Error " ,e.getMessage(),LocalTime.now());
		
		
		return new ResponseEntity<ErrorDetails> (error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
