package com.oops.constrct.this_call;


class A{
	A(){
		this(23);
		System.out.println("Called by 2nd construct of A");
	}
	A(int i){
		
		System.out.println("constructor with args");
	}
}
public class DemoCall {

	public static void main(String[] args) {

		A obj1 = new A();
	}

}
