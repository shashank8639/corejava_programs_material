package com.core2.bank_project;

public class DataController {

	//Controller
	public static void main(String[] args) {

		String model = "Name: Ravi, salary: 35000";
		
		saveData(model);
	}
	
	//Repository
	public static void saveData(String model) {

		System.out.println("=== Repository layer");
		System.out.println(model);
		System.out.println("Data is saved to file");
	}

}
