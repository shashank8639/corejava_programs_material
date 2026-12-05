package com.basics.methods;

public class PrintMethodArgs {

	public static void main(String[] args) {

		printName("Ravi");
		printName("Naveen");
		printName("Kishore");
		printName("Rishi");
	}
	
	public static void printName(String name) {
		
		System.out.println("Name: "+name);
		name = "Name is printed";
		System.out.println(name);
		
	}

}
