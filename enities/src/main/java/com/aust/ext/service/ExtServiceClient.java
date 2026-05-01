package com.aust.ext.service;

import com.aust.ext.dto.ExtUserRequest;
import com.aust.ext.dto.ExtUserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
//@Primary
@Profile("aust")
public class ExtServiceClient implements  ExtClient
{
	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	private RestTemplate userRestTemplate;

	private final static String url = "https://jsonplaceholder.typicode.com/users/";

	private final static String urlSave = "https://jsonplaceholder.typicode.com/users/save";

	@Override
	public ExtUserResponse getUserDate(int id)
	{
		HttpHeaders headers = new HttpHeaders();
		headers.add("Accept", "application/json");
		headers.add("Accept-Language","en");
		HttpEntity entity = new HttpEntity<>(null,headers);
		try
		{
			ResponseEntity<ExtUserResponse> response = restTemplate.exchange(url + id, HttpMethod.GET, entity, ExtUserResponse.class);
			if(response.getStatusCode().is2xxSuccessful())
			{
				return  response.getBody();
			}else
			{
				throw new RuntimeException("Failed to fetch user data from external service. Status code: " + response.getStatusCode());
			}
		}catch(HttpClientErrorException ex)
		{
			throw new RuntimeException("An error occurred while fetching user data from external service: " + ex.getMessage(), ex);
		}

	}

	@Override
	public String insertUser(ExtUserRequest requestBody)
	{
		HttpHeaders headers = new HttpHeaders();
		headers.add("Accept", "application/json");
		headers.add("Accept-Language","en");
		HttpEntity entity = new HttpEntity<>(requestBody,headers);
		try
		{
			ResponseEntity<String> response = userRestTemplate.exchange(url, HttpMethod.POST, entity, String.class);
			if(response.getStatusCode().is2xxSuccessful())
			{
				return  response.getBody();
			}else
			{
				throw new RuntimeException("Failed insert user data from external service. Status code: " + response.getStatusCode());
			}
		}catch(HttpClientErrorException ex)
		{
			throw new RuntimeException("An error occurred while fetching user data from external service: " + ex.getMessage(), ex);
		}

	}
}
