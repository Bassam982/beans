package com.aust.product.service;

import com.aust.product.dto.ProductRequest;
import com.aust.product.dto.ProductResponse;
import com.aust.product.model.Product;
import com.aust.product.repository.ProductRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService
{

	@Autowired
	private HttpServletRequest httpServletRequest;

	@Autowired
	private ProductRepository productRepository;

	public void saveProduct(ProductRequest productRequest)
	{
		//test if all required fields are present in the request

		if(productRequest.getName() == null)
		{
			//throw an exception
			throw new IllegalArgumentException("Product name is required");
		}
		if(productRequest.getPrice() <=0)
		{
			//throw an exception
			throw new IllegalArgumentException("Product price must be greater than zero");
		}



		//Call to repository to save product in database
		Product product = new Product();
		product.setName(productRequest.getName());
		product.setPrice(productRequest.getPrice());

		productRepository.save(product);


	}

	public List<ProductResponse> getProducts(String name, double price)
	{
		String sessionAttribute = (String) httpServletRequest.getAttribute("mySessionInAttribute");
		List<ProductResponse> globalProducts = new ArrayList<>();
		ProductResponse productResponse = new ProductResponse("Laptop", 1000);
		ProductResponse productResponse1 = new ProductResponse("Mobile", 500);
		ProductResponse productResponse2 = new ProductResponse(name, price);
		globalProducts.add(productResponse);
		globalProducts.add(productResponse1);
		return globalProducts;
	}
}
