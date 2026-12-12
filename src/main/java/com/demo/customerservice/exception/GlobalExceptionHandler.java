package com.demo.customerservice.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;

import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.demo.customerservice.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

 @ExceptionHandler(CustomerNotFoundException.class)
 public ResponseStructure<String> customerNotFound() {

  ResponseStructure<String> rs = new ResponseStructure<>();

  rs.setStatusCode(HttpStatus.NOT_FOUND.value());
  rs.setMessage("Customer Not Found");
  rs.setData("No Data");

  return rs;
 }
 
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseStructure<Map<String,String>> handleMethodArgumentNotValidEx(org.springframework.web.bind.MethodArgumentNotValidException ex) {
	Map<String,String> responcedata = new HashMap<String,String>();
	
	List<ObjectError>errors = ex.getAllErrors();
	ResponseStructure<Map<String,String>> responseStructure = new ResponseStructure();
	 
	for(ObjectError objectError : errors) {
		 FieldError fieldError =(FieldError) objectError;
		 responcedata.put(fieldError.getField(),fieldError.getDefaultMessage());
	}
	responseStructure.setMessage("INVALID DATA");
	responseStructure.setData(responcedata);
	responseStructure.setStatusCode(HttpStatus.NOT_ACCEPTABLE.value());
	
	return responseStructure;
	}
	 
 }