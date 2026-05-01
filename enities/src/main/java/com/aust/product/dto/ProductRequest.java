package com.aust.product.dto;

import java.util.List;

public class ProductRequest
{
	private String name;

	private double price;

	public List<String> getImageUrls()
	{
		return imageUrls;
	}

	public void setImageUrls(List<String> imageUrls)
	{
		this.imageUrls = imageUrls;
	}

	private List<String> imageUrls;



	public ProductRequest()
	{

	}
	public ProductRequest(String name, double price)
	{
		this.name = name;
		this.price = price;
	}

	public void setPrice(double price)
	{
		this.price = price;
	}

	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public double getPrice()
	{
		return price;
	}
}
