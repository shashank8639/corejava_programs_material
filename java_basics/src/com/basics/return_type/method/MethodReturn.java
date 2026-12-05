package com.basics.return_type.method;

public class MethodReturn {

	public static void main(String[] args) {

		System.out.println(getNumber());
		
		int value = getNumber();
		
		System.out.println(value);
	}
	
	public static int getNumber() {
		
		return 21;
	}

}
