package com.oops.has_a;

public class UseCar {

	public static void main(String[] args) {

		Engine e1 = new Engine(746);
		
		Car car1 = new Car(e1);
		
		car1.details();
		
		
		Car car2 = new Car(null);
		
		car2.details(); //runtime error
	}

}
