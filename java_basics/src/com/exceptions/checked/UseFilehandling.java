package com.exceptions.checked;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class UseFilehandling {

	public static void main(String[] args) {

		//to write the data into file - PrintWriter
		
		try {
			PrintWriter writer = new PrintWriter("student.txt");
			
			writer.println("Name: Ravi");
			writer.println("Course: Java fullstack");
			writer.println("Marks: 86");
			
			writer.close();
			
			System.out.println("Data written successfully");
			
		} catch (FileNotFoundException e) {

			e.printStackTrace();
		}
	}

}
