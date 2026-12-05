package com.basics.methods;

public class FirstMethod {

	public static void main(String[] args) {

		System.out.println("===== Main is started ======");
		//method signature to call the method - methodName(args);
		printData();
		System.out.println("all work is done.");
		
		
		System.out.println("===============");
		
		printData();
		System.out.println("all work is done.");
		
		
		System.out.println("End of the main method");
		
	}
	
	public static void printData() {
		
		System.out.println("This is the first method");
		System.out.println("This method executed from main method");
		System.out.println("End of this method");
	}

}
