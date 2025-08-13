package com.spring.beans;

public class Product {
	
	private int productId;
	private String productName;
	public Product(int productId, String productName) {
		super();
		this.productId = productId;
		this.productName = productName;
	}
	@Override
	public String toString() {
		return "product [productId=" + productId + ", productName=" + productName + "]";
	}
	
	
	
	
	}
	
	
	
	
	
	

