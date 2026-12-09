package com.basics.nonstatic;

public class BasicDemo {

//	String str = "non-static variable";
	int a=10;
	
	void call() {
		System.out.println("==== non-static or instance method===");
		System.out.println(a);
		System.out.println("=====end of instance method ====");
	}
	
	{
		System.out.println("nonstatic init block");
	}
	static {
		System.out.println("staic init block");
	}
	
	
	
	public static void main(String[] args) {

		System.out.println("=== main starts here =====");
		
		BasicDemo obj = new BasicDemo();
		System.out.println(obj);
		System.out.println(obj.a);
		
		obj.a = 20;
		obj.call();
		
		BasicDemo obj2 = new BasicDemo();
		System.out.println(obj2.a);
		
	}

}
