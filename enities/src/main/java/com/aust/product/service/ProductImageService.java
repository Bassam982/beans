package com.aust.product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import java.util.List;

@Service
public class ProductImageService
{
	public void getProductImage(String productName, List<String> imageUrl)
	{
		//test if all required fields are present in the request

		if(imageUrl == null)
		{
			//throw an exception
			throw new IllegalArgumentException("Image url is required");
		}
		if(imageUrl.isEmpty())
		{
			//throw an exception
			throw new IllegalArgumentException("At least one image url is required");
		}
		//Call to repository to save product image in database
		fetchUserData(1);
	}

	private String getIma()
	{
		RestTemplate resTemplate = new RestTemplate();
		HttpHeaders headers = new HttpHeaders();
		headers.add("x-sesseion","123");
		HttpEntity entity = new HttpEntity<>(null,headers);
		ResponseEntity<String> response = resTemplate.exchange("http://localhost:8080/api/v1/product/get-image", HttpMethod.GET, entity, String.class);
		if(response.getStatusCode().is2xxSuccessful())
		{
			//return response body
			return response.getBody();
		}
		else
		{
			//throw an exception
			throw new RuntimeException("Failed to get image");
		}
	}
	public String fetchUserData(int userId)
	{
		RestTemplate resTemplate = new RestTemplate();
		try {

			HttpHeaders headers = new HttpHeaders();
			headers.add("Accept", "application/json");
			HttpEntity<String> entity = new HttpEntity<>(null, headers);

			ResponseEntity<String> response = resTemplate.exchange(
					"https://jsonplaceholder.typicode.com/users/" + userId,
					HttpMethod.GET,
					entity,
					String.class
			);

			if(response.getStatusCode().is2xxSuccessful())
			{
				return response.getBody();
			}
			else
			{
				throw new RuntimeException("Failed to fetch user data");
			}
		} catch (Exception e) {
			throw new RuntimeException("Error fetching user data: " + e.getMessage(), e);
		}
	}
}
