package com.exceptions.checked;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class AppendDatatoFile {

	public static void main(String[] args) {

		try {
			FileWriter file = new FileWriter("student.txt", true);
			
			PrintWriter writer = new PrintWriter(file);
			
			writer.println("Job salary expection: 8Lpa +");
			writer.println("Dream company: Deloitte");
			
			writer.close();
			
			System.out.println("=== Data successfully appended ===");
			
		} catch (IOException e) {

			e.printStackTrace();
		}
		
	}

}
