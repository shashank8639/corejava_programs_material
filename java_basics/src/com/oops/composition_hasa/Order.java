package com.oops.composition_hasa;

public class Order {

	private int orderId;
	private OrderItem item;
	
	public Order(int orderId, String productName,double price, int quantity) {
		super();
		this.orderId = orderId;
		this.item = new OrderItem(productName, price, quantity);
	}
	
	public void displayOrder() {

		System.out.println("orderID: "+orderId);
		item.displayProducts();
		System.out.println("Total Amt: "+item.calculatePrice());
	}
}
