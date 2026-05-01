package com.aust.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandling
{
//	@ExceptionHandler(value = { IllegalArgumentException.class})
//	@ResponseBody
//	public ResponseEntity<GlobalResponse> handleException(IllegalArgumentException ex)
//	{
//		GlobalResponse response = new GlobalResponse(ex.getMessage(), null, false);
//		return new ResponseEntity<>(response, HttpStatus.OK);
//	}
	@ExceptionHandler(value = { ArithmeticException.class})
	@ResponseBody
	public ResponseEntity<GlobalResponse> handleException(ArithmeticException ex)
	{
		GlobalResponse response = new GlobalResponse(ex.getMessage(), null, false);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	@ExceptionHandler(value = { NullPointerException.class})
	@ResponseBody
	public ResponseEntity<GlobalResponse> handleException(NullPointerException ex)
	{
		GlobalResponse response = new GlobalResponse(ex.getMessage(), null, false);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@ExceptionHandler(value = { Exception.class})
	@ResponseBody
	public ResponseEntity<GlobalResponse> handleException(Exception ex)
	{
		if(ex instanceof  IllegalArgumentException)
		{
			GlobalResponse response = new GlobalResponse(ex.getMessage(), null, false);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

		if(ex instanceof HttpMessageNotReadableException)
		{
			GlobalResponse response = new GlobalResponse("HttpMessageNotReadableException "+ex.getMessage(), null, false);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

		GlobalResponse response = new GlobalResponse(ex.getMessage(), null, false);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}


}
