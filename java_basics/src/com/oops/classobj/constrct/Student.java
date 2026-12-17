package com.oops.classobj.constrct;

public class Student {

	String name;
	double tenthPer;
	double interPer;
	double degreePer;
	boolean interAttempt;
	boolean degreeAttempt;
	
	public Student(String name, double tenthPer, boolean inter) {
		super();
		this.name = name;
		this.tenthPer = tenthPer;
		this.interAttempt = inter;
	}
	public Student(String name, double tenthPer, double interPer, boolean degree) {
		super();
		this.name = name;
		this.tenthPer = tenthPer;
		this.interPer = interPer;
		this.degreeAttempt = degree;
	}
	public Student(String name, double tenthPer, double interPer, double degreePer) {
		super();
		this.name = name;
		this.tenthPer = tenthPer;
		this.interPer = interPer;
		this.degreePer = degreePer;
	}
	
	public void memoCard() {

		System.out.println("Name: "+this.name);
		System.out.println("Tenth %: "+this.tenthPer);
		if(this.interPer > 0.0)
		System.out.println("Inter %: "+this.interPer);
		else if(this.interAttempt)
			System.out.println(this.name+" didn't write properly so failed in Intermmediate");
		
		
		if(this.degreePer > 0.0)
			System.out.println("Degree %: "+this.degreePer);
		else if(this.interPer > 0.0)
			System.out.println(this.name+" didn't write exam properly in Degree");
	}
}
