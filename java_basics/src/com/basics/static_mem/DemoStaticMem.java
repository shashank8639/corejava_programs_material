package com.basics.static_mem;

public class DemoStaticMem {

	static String str = "static value";
	
	public static void main(String[] args) {

		System.out.println("main  method starts here");
		
		System.out.println(DemoStaticMem.str);
		
		DemoStaticMem.execute();
		
		System.out.println("========= Accessing directly ====");
		
		System.out.println(str);
		System.out.println("End of main method");
	}

	private static void execute() {

		System.out.println("====== static method ====");
		System.out.println("Static method accessed in main method");
		System.out.println("===== end of method ====");
	}

}
