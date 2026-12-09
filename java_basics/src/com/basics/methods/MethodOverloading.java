package com.basics.methods;

import java.lang.foreign.AddressLayout;

public class MethodOverloading {

	public static void main(String[] args) {

		add(12, 15);
		
		add(14, 16, 17);
	}

	private static void add(int i, int j, int k) {

		System.out.println("addition of 3 numbers");
		System.out.println("i+j+k : "+ (i+j+k));
	}

	private static void add(int a, int b) {

		System.out.println("addition of 2 numbers");
		System.out.println("a+b : "+(a+b));
	}

}
