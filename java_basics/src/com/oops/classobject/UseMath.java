package com.oops.classobject;

public class UseMath {

	public static void main(String[] args) {

		MathUtil math = MathUtil.getMathUtil();
		
		math.add(12, 3, 5, 6);
		
		math.multiply(2, 3, 4, 5);
		
		System.out.println("====");
		
		MathUtil m2 = MathUtil.getMathUtil();
		
		
		
		m2.add(3, 4, 5);
		System.out.println(math);
		System.out.println(m2);
		
		String str = "hello";
		System.out.println(str.hashCode());
		System.out.println(str.charAt(0));
		System.out.println(str.length());
		System.out.println(str.indexOf('l'));
		str = "hello world";
		System.out.println(str.hashCode());
		
		String m = "hello world";
		System.out.println(str.hashCode());
		
		System.out.println(Math.abs(-25));
		System.out.println(Math.max(10, 25));
		
	}

}
