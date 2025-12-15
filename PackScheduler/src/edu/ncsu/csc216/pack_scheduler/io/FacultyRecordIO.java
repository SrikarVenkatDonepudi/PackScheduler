package edu.ncsu.csc216.pack_scheduler.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;

import edu.ncsu.csc216.pack_scheduler.user.Faculty;
import edu.ncsu.csc216.pack_scheduler.util.LinkedList;

/**
 * Handles the file IO for the faculty User
 * @author Colby
 */
public class FacultyRecordIO {
	
	/**
     * Reads in faculty from a file. And calls processFaculty() method to create a Faculty
     * object for every valid line of Faculty Class field values. Heavily based on the readCourseRecords() 
     * method from GP1.
     * @param fileName the name of the file to read Faculty field values from for instantiation of faculty objects
     * @return a SortedList of faculty instantiated from the file read
     * @throws FileNotFoundException if a file with the specified name cannot be found
     * @throws IllegalArgumentException if the Faculty Constructor receives an error from the setter methods in Faculty
     */
	public static LinkedList<Faculty> readFacultyRecords(String fileName) throws FileNotFoundException{
	    LinkedList<Faculty> facultys = new LinkedList<Faculty>();
	    Scanner fileReader = new Scanner(new FileInputStream(fileName));  //Create a file scanner to read the file
	    while (fileReader.hasNextLine()) { //While we have more lines in the file
            //Read the line, process it in readCourse, and get the object
            //If trying to construct a Course in readCourse() results in an exception, flow of control will transfer to the catch block, below
            Faculty faculty = processFaculty(fileReader.nextLine()); 
            if (faculty != null) {
                facultys.add(faculty); //Add to the ArrayList!
            }
        }
	    
	    
	    fileReader.close();
	    //Return the ArrayList with all the courses we read!
	    return facultys;
	}
	
	/**
	 * Scans a line of faculty data passed in that contains Faculty object field values 
	 * and calls the Faculty class constructor to create Faculty objects.
	 *
	 * @param nextLine a comma-separated string from the source file containing faculty information
	 *                 in the order: firstName, lastName, id, email, hashPW, maxCredits
	 * @return a Faculty object created using the provided data field data in nextLine parameter
	 * @throws IllegalArgumentException if the Faculty Constructor receives an error from the setter methods in Faculty
	 */
	private static Faculty processFaculty(String nextLine) {
	    
	    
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
            return new Faculty(firstName, lastName, id, email, hashPW, maxCredits);
	    } catch (Exception e){
	    	lineScanner.close();
	    	return null;
    	}
	    
	}


	/**
	 * Processes the Faculty object into the file. By calling the Faculty object's toString() method
	 * and writing the returned string to a new file of the provided file name.
	 *
	 * @param fileName name of the file
	 * @param facultyDirectory name of the directory
	 * @throws IOException when the object is unable to be written to the file
	 */
    public static void writeFacultyRecords(String fileName, LinkedList<Faculty> facultyDirectory) throws IOException {
        PrintStream fileWriter = new PrintStream (new File(fileName));
        for(int i = 0; i < facultyDirectory.size(); i++) {
            fileWriter.println(facultyDirectory.get(i).toString());
        }
		fileWriter.close();
	}
}
