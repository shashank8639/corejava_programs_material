package com.oops.has_a;

public class Car {

	private Engine engine;

	public Car(Engine engine) {
		super();
		this.engine = engine;
	}
	
	public void details() {

		System.out.println("Car details: ");
		engine.power();
	}
}
