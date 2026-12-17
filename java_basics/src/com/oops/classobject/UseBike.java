package com.oops.classobject;

import java.util.Scanner;

//UserLogic
public class UseBike {

	public static void main(String[] args) {

		Bike b1 = new Bike();
		
		b1.brand = "Yamaha";
		b1.color = "Blue";
		b1.typeOfEng = "Diesel";
		b1.mileage = 35;
		b1.highSpeed = 180;
		
		b1.displayInformation();
		
		Bike b3 = new Bike(b1);
		
		b3.color = "Red";
		
		b3.displayInformation();
		
		Bike b4 = new Bike(b1);
		
		b4.color = "White";
		
		b4.displayInformation();
		
		
		Bike b5 = new Bike(b1);
		
		b5.color = "Red";
		
		b5.displayInformation();
		
		
		Bike b2 = new Bike();
		
		b2.brand = "Hero Honda";
		b2.color = "Black";
		b2.typeOfEng = "Petrol";
		b2.mileage = 55;
		b2.highSpeed = 140;
		
		b2.displayInformation();
		
		
		System.out.println("===============");
		
		Scanner scanner = new Scanner(System.in);
		
		Bike b3 = new Bike();
		System.out.println("enter the brand: ");
		b3.brand = scanner.nextLine();
		
		System.out.println("enter the color: ");
		b3.color = scanner.next();
		
		System.out.println("enter the type of engine");
		b3.typeOfEng = scanner.next();
		
		System.out.println("enter the mileage: ");
		b3.mileage = scanner.nextInt();
		
		System.out.println("enter the highspeed: ");
		b3.highSpeed = scanner.nextInt();
		
		b3.displayInformation();
		
		
	}

}
