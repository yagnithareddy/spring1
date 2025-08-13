package com.spring.beans;

public class Order {
	
	private int orderId;
	private String personName;
	private double cost;
	private Product product;
	public Order(int orderId, String personName, double cost, com.spring.beans.Product product) {
		super();
		this.orderId = orderId;
		this.personName = personName;
		this.cost = cost;
		this.product = product;
	}
	@Override
	public String toString() {
		return "order [orderId=" + orderId + ", personName=" + personName + ", cost=" + cost + ", product=" + product
				+ "]";
	}
	
	
	

}
