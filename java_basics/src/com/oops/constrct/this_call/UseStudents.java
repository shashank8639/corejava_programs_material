package com.oops.constrct.this_call;

public class UseStudents {

	public static void main(String[] args) {
		
		// Final case we take students who
		// stopped education and got married.
		
		Student s1 = new Student("Pulla rao", 61);
		
		s1.memoCard();
		
		System.out.println("===========");
		Student s2 = new Student("Roshan", 58, 65);
		
		s2.memoCard();
		
		System.out.println("==============");
		Student s3 = new Student("Ketan", 58, 68, 76);
		
		s3.memoCard();
		
	}
	
}
