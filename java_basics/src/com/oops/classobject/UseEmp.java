package com.oops.classobject;

public class UseEmp {

	public static void main(String[] args) {

		Emp emp1 = new Emp("Harikrishna", 27);
		
		
		emp1.empDetails();
		
		System.out.println(emp1);
		
		Emp emp2 = new Emp(emp1);
		
		emp2.empDetails();
		
	}

}
