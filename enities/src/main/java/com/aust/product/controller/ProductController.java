package com.aust.product.controller;

import com.aust.config.GlobalResponse;
import com.aust.product.dto.ProductRequest;
import com.aust.product.dto.ProductResponse;
import com.aust.product.service.ProductImageService;
import com.aust.product.service.ProductService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

//We build a CRUD(Create,Read,Update and delete) APIs for the products
@RestController
//Global Url mapping for the products
@RequestMapping("/p/v1/products")

public class ProductController
{
	Logger log = Logger.getLogger(ProductController.class.getName());

	private final ProductService productService;

	@Autowired
	private HttpServletRequest httpServletRequest;

	@Autowired
	private HttpServletResponse httpServletResponse;
	@Autowired
	private ProductImageService productImageService;

	//Constructor injection of the service layer
	public ProductController(ProductService productService)
	{
		this.productService = productService;
	}

	//To retreive all the products
	@GetMapping
	public ResponseEntity<GlobalResponse> getProdducts(@RequestParam(required = false, name = "name") String name,
			@RequestParam(required = false, name = "price") double price)
	{
//				String i = "0";
//				Integer j = 5 / Integer.parseInt(i);

		String session  = httpServletRequest.getHeader("session");
		log.info("Session id is "+session);

		httpServletRequest.setAttribute("mySessionInAttribute",session);

		List<ProductResponse> globalProducts = productService.getProducts(name,price);
		httpServletResponse.addHeader("token", UUID.randomUUID().toString());

		httpServletResponse.addCookie(new Cookie("myCookie", "cookieValue"));

		GlobalResponse globalResponse = new GlobalResponse("Products retrieved successfully", globalProducts, true);
		return new ResponseEntity<>(globalResponse, HttpStatus.OK);
	}

	@RequestMapping(value = "/global")
	public ResponseEntity<Void> products()
	{
		return new ResponseEntity<>(HttpStatus.OK);
	}

	//To save the products
	@PostMapping
	public ResponseEntity<GlobalResponse> saveProdducts(@RequestBody ProductRequest productRequest)
	{
		// call the service layer to save the products in the database


		//old code without global exception handling
//		try
//		{
//			productService.saveProduct(productRequest);
//		}
//		catch(IllegalArgumentException e)
//		{
//			return new ResponseEntity(new GlobalResponse(e.getMessage(), null, false), HttpStatus.BAD_REQUEST);
//		}
		//new code with global exception handling
		productService.saveProduct(productRequest);
		//productImageService.saveProductImage(productRequest.getName(), productRequest.getImageUrls());

		GlobalResponse globalResponse = new GlobalResponse("Products saved successfully", productRequest, true);
		return new ResponseEntity<>(globalResponse, HttpStatus.CREATED);
	}

	// to update the products
	@PutMapping
	public ResponseEntity<GlobalResponse> updateProdducts(@RequestBody ProductRequest productRequest)
	{
		// call the service layer to update the products in the database

		GlobalResponse globalResponse = new GlobalResponse("Products updated successfully", productRequest, true);
		return new ResponseEntity<>(globalResponse, HttpStatus.OK);
	}

	// to delete the products
	//@DeleteMapping("/p/v1/products") we comment it because we have already defined the global url mapping for the products
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProducts(@PathVariable(name = "id") String id)
	{
		// call the service layer to delete the products in the database
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@GetMapping("/fetch-image")
	public ResponseEntity<GlobalResponse> getProductImage(@RequestParam(required = false, name = "name") Long name)
	{
		productImageService.getProductImage("productName", List.of("imageUrl1","imageUrl2"));
		return new ResponseEntity<>(HttpStatus.OK);
	}



}
