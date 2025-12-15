package edu.ncsu.csc216.pack_scheduler.io;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.PrintStream;
import java.io.File;

import edu.ncsu.csc216.pack_scheduler.user.Student;
import edu.ncsu.csc217.collections.list.SortedList;


/**
 * Provides static methods to read and write student record files.
 * @author Ian Patrick
 * @author Swara Belur
 */
public class StudentRecordIO {

    /**
     * Reads in students from a file. And calls processStudent() method to create a Student
     * object for every valid line of Student Class field values. Heavily based on the readCourseRecords() 
     * method from GP1.
     * @param fileName the name of the file to read Student field values from for instantiation of student objects
     * @return a SortedList of students instantiated from the file read
     * @throws FileNotFoundException if a file with the specified name cannot be found
     * @throws IllegalArgumentException if the Student Constructor receives an error from the setter methods in Student
     */
	public static SortedList<Student> readStudentRecords(String fileName) throws FileNotFoundException{
	    SortedList<Student> students = new SortedList<Student>();
	    Scanner fileReader = new Scanner(new FileInputStream(fileName));  //Create a file scanner to read the file
	    while (fileReader.hasNextLine()) { //While we have more lines in the file
            //Read the line, process it in readCourse, and get the object
            //If trying to construct a Course in readCourse() results in an exception, flow of control will transfer to the catch block, below
            Student student = processStudent(fileReader.nextLine()); 
            if (student != null) {
                students.add(student); //Add to the ArrayList!
            }
        }
	    
	    
	    fileReader.close();
	    //Return the ArrayList with all the courses we read!
	    return students;
	}
	
	/**
	 * Scans a line of student data passed in that contains Student object field values 
	 * and calls the Student class constructor to create Student objects.
	 *
	 * @param nextLine a comma-separated string from the source file containing student information
	 *                 in the order: firstName, lastName, id, email, hashPW, maxCredits
	 * @return a Student object created using the provided data field data in nextLine parameter
	 * @throws IllegalArgumentException if the Student Constructor receives an error from the setter methods in Student
	 */
	private static Student processStudent(String nextLine) {
	    
	    
	    String firstName;
	    String lastName;
	    String id;
	    String email;
	    String hashPW;
	    int maxCredits;   
	    
	    Scanner lineScanner = new Scanner(nextLine);
	    lineScanner.useDelimiter(",");
	    
	    try {
	        firstName = lineScanner.next();
            lastName = lineScanner.next();
            id = lineScanner.next();
            email = lineScanner.next();
            hashPW = lineScanner.next();
            maxCredits = lineScanner.nextInt();
            lineScanner.close();
            return new Student(firstName, lastName, id, email, hashPW, maxCredits);
	    } catch (Exception e){
	    	lineScanner.close();
	    	return null;
    	}
	    
	}


	/**
	 * Processes the Student object into the file. By calling the Student object's toString() method
	 * and writing the returned string to a new file of the provided file name.
	 *
	 * @param fileName name of the file
	 * @param studentDirectory name of the directory
	 * @throws IOException when the object is unable to be written to the file
	 */
    public static void writeStudentRecords(String fileName, SortedList<Student> studentDirectory) throws IOException {
        PrintStream fileWriter = new PrintStream (new File(fileName));
        for(int i = 0; i < studentDirectory.size(); i++) {
            fileWriter.println(studentDirectory.get(i).toString());
        }
		fileWriter.close();
	}

}
