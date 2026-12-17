package com.oops.classobject;

public class Emp {

	 String name;
	 int age;
	 public Emp(String name, int age) {
		this.name = name;
		this.age = age;
	 }
	 
	 public Emp(Emp other) {
		 this.name = other.name;
		 this.age = other.age;
	 }
	 
	 public void empDetails() {

		 System.out.println("Emp name: "+this.name);
		 System.out.println("age: "+this.age);
	}
}
