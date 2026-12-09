package com.basics.methods;

public class PassByvalue {
	
	
	public static void main(String[] args) {

		int k=32;
		
		print(k);
		System.out.println(k);
		
		
		StringBuilder sb = new StringBuilder("Hello");
		
		modifyString(sb); //changing the above object data
		System.out.println(sb); //Hello world
	}

	private static void modifyString(StringBuilder sb) {

		sb.append("World");
	}

	private static void print(int k) {

		k = 35;
		System.out.println(k);
	}

}
