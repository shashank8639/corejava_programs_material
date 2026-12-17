package com.oops.classobject;

//Business Logic
public class Bike {

	String brand;
	String color;
	String typeOfEng;
	int mileage;
	int highSpeed;

	public Bike() {
		// TODO Auto-generated constructor stub
	}
	public Bike(String brand, String color, String typeOfEng, int mileage, int highSpeed) {
		super();
		this.brand = brand;
		this.color = color;
		this.typeOfEng = typeOfEng;
		this.mileage = mileage;
		this.highSpeed = highSpeed;
	}

	
	public Bike(Bike other) {
		this.brand = other.brand;
		this.color = other.color;
		this.typeOfEng = other.typeOfEng;
		this.mileage = other.mileage;
		this.highSpeed = other.highSpeed;
	}

	public void displayInformation() {

		System.out.println(this);
		System.out.println("Brand " + this.brand);
		System.out.println("Color " + this.color);
		System.out.println("eng type: " + this.typeOfEng);
		System.out.println("mileage: " + this.mileage);
		System.out.println("High speed: " + this.highSpeed);
	}
}
