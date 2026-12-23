package com.oops.composition_hasa;

public class OrderItem {

	private String productName;
	private double price;
	private int quantity;
	public OrderItem(String productName, double price, int quantity) {
		super();
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}
	
	public double calculatePrice() {

		return price * quantity;
	}
	
	public void displayProducts() {

		System.out.println("Product: "+productName);
		System.out.println("price: "+price);
		System.out.println("quantity: "+quantity);
	}
}
