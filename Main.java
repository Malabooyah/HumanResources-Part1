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
		
		Person testPerson = new Person("Test", 170, 70);
		PersonSet people = new PersonSet();
		
		
		try {
			//Reads the File
			File inputFile = new File(filename);
			Scanner fileReader = new Scanner(inputFile);
			
			//Skips header
			if (fileReader.hasNextLine()) {
				fileReader.nextLine();
			}
			
			while (fileReader.hasNext()) {
                String name = fileReader.next();
                double height = fileReader.nextDouble();
                double weight = fileReader.nextDouble();

                Person p = new Person(name, height, weight);
				people.add(p);
            }

            fileReader.close();	
			
			//Write to New File
			FileWriter writer = new FileWriter("output.txt");
			writer.write("Name\tHeight(cm)\tWeight(kg)\n");
            writer.write(people.toString());
			writer.close();
			System.out.println("Data written to file");
		}
		
		catch(IOException e) {
			e.printStackTrace();
		}
	}
}
