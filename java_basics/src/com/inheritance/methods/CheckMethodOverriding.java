package com.inheritance.methods;

class Parent{
	void talent() {
		System.out.println("Study hard get job");
	}
}
class Child extends Parent{

	@Override
	void talent() {
		
		System.out.println("Study everything which is ur favorite while doing job");
	}
	
	
}
public class CheckMethodOverriding {

	public static void main(String[] args) {

		Parent parent = new Child();
		
		parent.talent();
	}

}
