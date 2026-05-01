package com.aust.ext.service;

import com.aust.ext.dto.ExtUserRequest;
import com.aust.ext.dto.ExtUserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Profile("test")
public class ExtServiceClient2 implements  ExtClient
{
	@Autowired
	private RestTemplate restTemplate2;
	@Override
	public ExtUserResponse getUserDate(int id)
	{
		return null;
	}

	@Override
	public String insertUser(ExtUserRequest requestBody)
	{
		return "";
	}
}
