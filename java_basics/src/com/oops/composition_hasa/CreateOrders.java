package com.oops.composition_hasa;

public class CreateOrders {

	public static void main(String[] args) {

		Order order1 = new Order(1001, "Laptop", 62000, 2);
		
		order1.displayOrder();
		System.out.println("============");
		Order order2 = new Order(1002, "POCO X6 5g", 20000, 2);
		
		order2.displayOrder();
	}

}
