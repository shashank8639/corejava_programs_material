package com.oops.has_a;

public class Engine {

	private int horsePower;

	public Engine(int horsePower) {
		super();
		this.horsePower = horsePower;
	}
	
	public void power() {

		System.out.println("horsePower: "+horsePower);
	}
}
