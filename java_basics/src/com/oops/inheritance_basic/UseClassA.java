package com.oops.inheritance_basic;


class A {
	
}

public class UseClassA {

	public static void main(String[] args) {
		
		A obj1 = new A();
		System.out.println(obj1); //compilers adds toString()
		System.out.println(obj1.toString());
		System.out.println(obj1.hashCode());
	}
}
