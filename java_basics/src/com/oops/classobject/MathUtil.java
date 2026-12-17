package com.oops.classobject;

//Singleton Pattern
public class MathUtil {

	private static MathUtil object;
	
	private MathUtil() {

	}
	
	//Helper method
	public static MathUtil getMathUtil() {

//		if(object==null) {
//			object = new MathUtil();
//			System.out.println(object);
//			return object;
//		}
//		System.out.println(object);
//		return object;
		
		return new MathUtil();
	}
	
	public void add(int... nums) {

		int sum = 0;
		for(int k: nums)
			sum += k;
		System.out.println(sum);
	}
	
	public void multiply(int... nums) {

		int product = 1;
		for(int k: nums)
			product *= k;
		System.out.println(product);
	}
}
