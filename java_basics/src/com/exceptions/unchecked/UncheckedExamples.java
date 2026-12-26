package com.exceptions.unchecked;

public class UncheckedExamples {

	public static void main(String[] args) {

		System.out.println("=== Unchecked Exception examples ===");
		
		System.out.println("== Arithmetic exception example if(1/0) ===");
		System.out.println(1/1);
		
		System.out.println("=======");
		
		System.out.println("=== ArrayIndex exception  ===");
		System.out.println("=== if new int[2] -> a[2] exception  ===");
		int[] arr = new int[3];
		arr[2] = 3; //exception
		System.out.println("======");
		
		System.out.println("=== StringIndex exception ===");
		System.out.println("=== if str='abc' -> str.charAt(3) ===");
		String str = "abc";
		System.out.println(str.charAt(2));
		System.out.println("=====");
		
		System.out.println("=== Nullpointer exception ===");
		System.out.println("=== if str=null -> str.charAt(1)  ===");
		String str2 = null;
		System.out.println(str2.charAt(3));
		System.out.println("=====");
		
	}

}
