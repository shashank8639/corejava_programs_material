package com.inheritance.part2_methods;

class A{
	
}

class B extends A{
	
}

public class CheckNarrowReference {

	public static void main(String[] args) {

		//auto-widening the reference
		
		A  obj = new B();
		
		//to perform narrowing reference 1st auto-widening reference required
		
		//B obj2 = (B)new A();   //Exception (Runtime error) by JVM
		
		B obj2 = (B) obj; //narrowing reference helps to access sub class members
		
	}

}
