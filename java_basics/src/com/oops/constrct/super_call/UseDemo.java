package com.oops.constrct.super_call;

class A {
	int a = 3;
	A(){
		System.out.println("class A constructor");
	}
	
	void display() {
		System.out.println("Hello from A");
	}
}

class B extends A{
	
	int n = 36;
	B(){
		super();
		System.out.println("class B constructor");
	}
}
public class UseDemo {

	public static void main(String[] args) {

		B obj1 = new B();
		System.out.println(obj1.a);
		obj1.display();
		
		System.out.println(obj1.n);
	}

}
