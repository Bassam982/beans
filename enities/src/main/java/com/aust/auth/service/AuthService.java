package com.aust.auth.service;

import com.aust.auth.dto.LoginRequestDTO;
import com.aust.auth.model.AuthEntity;
import com.aust.auth.repository.AuthRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService
{

	@Autowired
	private AuthRepository authRepository;


	@Autowired
	private HttpServletRequest httpServletRequest;


	public String login(LoginRequestDTO request)
	{
		//Here we will validate the username and password with the database and if valid we will generate a token and return it to the client
		if(request.getUsername() == null)
		{
			throw new IllegalArgumentException("Username cannot be null");
		}
		if(request.getPassword() == null)
		{
			throw new IllegalArgumentException("Password cannot be null");
		}
		if(!"csi409".equals(httpServletRequest.getHeader("x-source")))
		{
			throw new RuntimeException("Unauthorized");
		}

		AuthEntity entity = authRepository.findByUsernameAndPassword(request.getUsername(), request.getPassword());
		if(entity == null)
		{
			throw new IllegalArgumentException("Invalid username or password");
		}
		String token = request.getUsername() + ":" + request.getPassword();
		return token;
	}

	public AuthEntity register(LoginRequestDTO request)
	{
		if(request.getUsername() == null)
		{
			throw new IllegalArgumentException("Username cannot be null");
		}
		if(request.getPassword() == null)
		{
			throw new IllegalArgumentException("Password cannot be null");
		}
		AuthEntity entity = new AuthEntity();
		entity.setUsername(request.getUsername());
		entity.setPassword(request.getPassword());
		return authRepository.save(entity);
	}
}
