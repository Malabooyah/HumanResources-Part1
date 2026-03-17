/*
Malachi Bennett
3-2-26
Purpose: Java OOP project that reads, cleans, and rewrites HR data while 
preventing duplicate entries.


This code is provided to give you a
starting place. It should be modified.
No further imports are needed.
To earn full credit, you must also
answer the following questions:

Q1: Car and Engine are related
by which, Inheritance or Composition?
-->Composition
Q2: Color and Red are related
by which, Inheritance or Composition?
-->Inheritance
Q3: Shirt and Clothing are related
by which, Inheritance or Composition?
-->Inheritance
Q4: Furniture and Desk are related
by which, Inheritance or Composition?
-->Inheritance
Q5: CellPhone and Battery are related
by which, Inheritance or Composition?
-->Composition
*/

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		System.out.println();
		if (args.length < 1) {
			System.out.println("Usage: java Main hr.txt");
			return;
		}
		
		String filename = args[0];
		
		/*
		// Don't overcomplicate the data
		// reading. After skipping the
		// first row, you can use the 
		// following to read a row of
		// character info, assuming your
		// Scanner is named "fileReader"
		String name = fileReader.next();
		double height = fileReader.nextDouble();
		double weight = fileReader.nextDouble();
		*/
		
		//Two sets: one ordered, one converted
		PersonOrderedSet orderedPeople = new PersonOrderedSet();
		PersonImperialSet imperialPeople = new PersonImperialSet();
		
		
		try {
			//Reads the File
			File inputFile = new File(filename);
			Scanner fileReader = new Scanner(inputFile);
			
			//Skips header
			if (fileReader.hasNextLine()) {
				fileReader.nextLine();
			}
			//reads file data
			while (fileReader.hasNext()) {
                String name = fileReader.next();
                double height = fileReader.nextDouble();
                double weight = fileReader.nextDouble();
				
				//Create seperate objects to avoid mutation issues
				Person orderedPerson = new Person(name, height, weight);
				Person imperialPerson = new Person(name, height, weight);

                Person p = new Person(orderedPerson);
				imperialPeople.add(imperialPerson);
            }

            fileReader.close();	
			
			//Writes to New Files
			String orderedHeader = "Name\t\tHeight (cm)\tWeight(kg)";
			String imperialHeader = "Name\t\tHeight (in)\tWeight (lb)";
			
			String orderedOutput = orderedPeople.getFormattedData(orderedHeader);
			String imperialOutput = imperialPeople.getFormattedData(imperialHeader);
			
			System.out.println("Ordered Data");
			System.out.println(orderedOutput);
			
			System.out.println("Imperial Data");
			System.out.println(imperialOutput);
			
			//Writes Ordered file
			FileWriter orderedWriter = new FileWriter("hr_ordered_set_output.txt");
			orderedWriter.write(orderedOutput);
			orderedWriter.close();
			
			//Writes Imperial file
			FileWriter imperialWriter = new FileWriter("hr_ordered_set_output.txt");
			orderedWriter.write(imperialOutput);
			imperialWriter.close();
			
		}
		
		catch(IOException e) {
			System.out.println("Error reading or writing file: " + e.getMessage());
		}
	}
}
