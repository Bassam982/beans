package com.aust.auth.controller;

import com.aust.auth.dto.LoginRequestDTO;
import com.aust.auth.model.AuthEntity;
import com.aust.auth.service.AuthService;
import com.aust.config.GlobalResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController
{

	@Autowired
	private AuthService authService;

	@PostMapping("/login")
	public ResponseEntity login( HttpServletResponse httpServletResponse,@RequestBody LoginRequestDTO request)
	{
		//Here we will validate the username and password with the database and if valid we will generate a token and return it to the client
		String token  = authService.login(request);
		httpServletResponse.addHeader("token", token);
		return new ResponseEntity(HttpStatus.OK);
	}
	@PostMapping("/register")
	public ResponseEntity<GlobalResponse> register(@RequestBody LoginRequestDTO request)
	{
		AuthEntity entity = authService.register(request);
		GlobalResponse globalResponse = new GlobalResponse("register successfully", entity, true);
		return new ResponseEntity(globalResponse,HttpStatus.OK);
	}

	@PostMapping(value="/authenticate",consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public ResponseEntity authenticate(HttpServletResponse httpServletResponse,@RequestParam(name="username") String username,@RequestParam(name="password") String password)
	{

		LoginRequestDTO request = new LoginRequestDTO();
		request.setUsername(username);
		request.setPassword(password);
		String token  = authService.login(request);
		httpServletResponse.addHeader("token", token);
		return new ResponseEntity(HttpStatus.OK);
	}

	@PostMapping(value="/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity uploadFile(@RequestParam("file") MultipartFile file)
	{
		return new ResponseEntity(HttpStatus.OK);
	}


}
