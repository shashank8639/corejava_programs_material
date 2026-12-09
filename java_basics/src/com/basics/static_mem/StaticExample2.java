package com.basics.static_mem;

public class StaticExample2 {

	static String str = "static value";

	private static void execute() {

		System.out.println("just static method");
	}

	public static void main(String[] args) {

		System.out.println("===========================");
		System.out.println("===== main starts here ====");

		System.out.println(StaticExample2.str);

		System.out.println("==== local variable str ====");
		String str = "local value";
		System.out.println(str);
		System.out.println("========");

		StaticExample2.execute();
		System.out.println("===== End of main method =====");

	}

	static {

		System.out.println("==== load the resources =======");
		System.out.println("=== Load the API software whether it's is java api or 3rd party api");
		
		execute();
		System.out.println(str);
		
		System.out.println("========================");
	}

}
