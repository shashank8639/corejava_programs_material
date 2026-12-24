package com.oops.inheritance_basic;

class Parent {
	public Parent() {
		System.out.println("Parent class constructor (super class)");
	}
}
class Child extends Parent {
	public Child() {
		System.out.println("Child class constructor (sub class)");
	}
}
public class SuperClasses {

	public static void main(String[] args) {

		Child ch1 = new Child();
		
	}

}
