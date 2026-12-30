package com.cor3.bank_project;

import java.util.Random;

public class DataController {

	//Controller
	public static void main(String[] args) {

//		String model = "Name: Ravi, salary: 35000";
//		
//		saveData(model);
		
		
		Random random = new Random();
		long accNum;
		
		
		accNum = 1000_000_0001L + random.nextLong(9000_000_000l);
		
		accNum /= 10;
		System.out.println(accNum);
		
		
		//PIN - 4digits 1000 +
		accNum = 1000+random.nextInt(9000);
		
		System.out.println(accNum);
	}
	
	//Repository
	public static void saveData(String model) {

		System.out.println("=== Repository layer");
		System.out.println(model);
		System.out.println("Data is saved to file");
	}

}
