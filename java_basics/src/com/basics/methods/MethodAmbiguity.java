package com.basics.methods;

public class MethodAmbiguity {

	public static void main(String[] args) {

		add(1, 4.0);
	}

	private static void add(int i, double j) {
		System.out.println();
		
	}
	
	private static void add(double a, int j) {
		// TODO Auto-generated method stub
		
	}

}
