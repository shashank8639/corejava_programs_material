package com.oops.constrct.this_call;

public class Student {

	String name;
	double tenthPer;
	double interPer;
	double degreePer;

	
	public Student(String name, double tenthPer) {
		super();
		this.name = name;
		this.tenthPer = tenthPer;
		System.out.println("constructor 1");
	}
	public Student(String name, double tenthPer, double interPer) {
		
		this(name, tenthPer);
		this.interPer = interPer;
		System.out.println("Constructor 2");
	}
	public Student(String name, double tenthPer, double interPer, double degreePer) {
		
		this(name, tenthPer, interPer);
		this.degreePer = degreePer;
		System.out.println("Constructor 3");
	}
	
	public void memoCard() {

		System.out.println("Name: "+this.name);
		System.out.println("Tenth %: "+this.tenthPer);
		if(this.interPer > 0.0)
		System.out.println("Inter %: "+this.interPer);
		
		if(this.degreePer > 0.0)
			System.out.println("Degree %: "+this.degreePer);
	}
}

