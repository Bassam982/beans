package com.aust.ext.controller;

import com.aust.config.GlobalResponse;
import com.aust.ext.dto.ExtUserRequest;
import com.aust.ext.dto.ExtUserResponse;
import com.aust.ext.service.ExtClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ext/users")
public class ExtUserController
{
	@Autowired
	//@Qualifier("extServiceClient")
	private ExtClient extClient;

	@GetMapping
	public ResponseEntity<GlobalResponse> getProductImage(@RequestParam(required = false, name = "id") int id)
	{
		ExtUserResponse response = extClient.getUserDate(id);
		GlobalResponse globalResponse = new GlobalResponse("done", response, true);
		return new ResponseEntity<>(globalResponse,HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<GlobalResponse> getProductImage(@RequestBody ExtUserRequest extUserRequest)
	{
		String response = extClient.insertUser(extUserRequest);
		GlobalResponse globalResponse = new GlobalResponse("done", response, true);
		return new ResponseEntity<>(globalResponse,HttpStatus.OK);
	}
}
