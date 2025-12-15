/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.directory.FacultyDirectory;
import edu.ncsu.csc216.pack_scheduler.manager.RegistrationManager;
import edu.ncsu.csc217.collections.list.SortedList;

/**
 * Reads Course records from text files.  Writes a set of CourseRecords to a file.
 * 
 * @author Peter Holt
 * @author Sarah Heckman
 */
public class CourseRecordIO {

	/**
     * Reads course records from a file and generates a list of valid Courses.  Any invalid
     * Courses are ignored. Duplicate courses will be ignored after first Course if found with same
     * name, title, and section. If the file to read cannot be found or the permissions are incorrect
     * a File NotFoundException is thrown. 
     * @param fileName file to read Course records from
     * @return a list of valid Courses
     * @throws FileNotFoundException if the file cannot be found or read
     */
	public static SortedList<Course> readCourseRecords(String fileName) throws FileNotFoundException {
	    Scanner fileReader = new Scanner(new FileInputStream(fileName));  //Create a file scanner to read the file
	    SortedList<Course> courses = new SortedList<Course>(); //Create an empty array of Course objects
	    while (fileReader.hasNextLine()) { //While we have more lines in the file
	        try { //Attempt to do the following
	            //Read the line, process it in readCourse, and get the object
	            //If trying to construct a Course in readCourse() results in an exception, flow of control will transfer to the catch block, below
	            Course course = readCourse(fileReader.nextLine()); 

	            //Create a flag to see if the newly created Course is a duplicate of something already in the list  
	            boolean duplicate = false;
	            //Look at all the courses in our list
	            for (int i = 0; i < courses.size(); i++) {
	                //Get the course at index i
	                Course current = courses.get(i);
	                //Check if the name and section are the same
	                if (course.getName().equals(current.getName()) &&
	                        course.getSection().equals(current.getSection())) {
	                    //It's a duplicate!
	                    duplicate = true;
	                    break; //We can break out of the loop, no need to continue searching
	                }
	            }
	            //If the course is NOT a duplicate
	            if (!duplicate) {
	                courses.add(course); //Add to the ArrayList!
	            } //Otherwise ignore
	        } catch (IllegalArgumentException e) {
	            //The line is invalid b/c we couldn't create a course, skip it!
	        }
	    }
	    //Close the Scanner b/c we're responsible with our file handles
	    fileReader.close();
	    //Return the ArrayList with all the courses we read!
	    return courses;
	}
	
	/**
	 *  This method is passed a line from a file in a comma delimited format and then parses through
	 *  this line to create and return a new course object.
	 * @param line is the line from the source document as a comma delimited list of
	 * name,title,section,creditHours,instructor,meetingDay,startTime,endTime
	 * or name,title,section,creditHours,instructor,A
	 * @return a newly constructed course object from the course information in the line parameter
	 * @throws IllegalArgumentException if format of line parameter is does not match expected format or is missing values
	 */
	private static Course readCourse(String line) {
		   //construct Scanner to process the line parameter
		   Scanner lineReader = new Scanner(line);
		   //set the delimiter to ","
		   lineReader.useDelimiter(",");
		   
		   String name;
		   String title;
		   String section;
		   int creditHours;
		   String instructorId;
		   int enrollmentCap;
		   String meetingDays;
		   int startTime = 0;
		   int endTime = 0;
		   
		   try {
			   
			   //read in tokens for name, title, section, credits, instructorId, and meetingDays and store in local variables
			   name = lineReader.next();
			   title = lineReader.next();
			   section = lineReader.next();
			   creditHours = lineReader.nextInt();
			   instructorId	= lineReader.next();			  
			   enrollmentCap = lineReader.nextInt();
			   meetingDays = lineReader.next();			  
			  
			   if ("A".equals(meetingDays)) {
				   if (lineReader.hasNextInt()) {
					   lineReader.close();
					   throw new IllegalArgumentException("Invalid meetingDays and times");
				   } else {
					   Course courseLine = new Course(name, title, section, creditHours, null, enrollmentCap, meetingDays);
			         
					   //Check if the input instructorId is already within the list of faculty.
					   FacultyDirectory facultyDirectory = RegistrationManager.getInstance().getFacultyDirectory();
					   if (facultyDirectory.getFacultyById(instructorId) != null) {
						   facultyDirectory.getFacultyById(instructorId).getSchedule().addCourseToSchedule(courseLine);
					   }
			         
					   lineReader.close();
					   return courseLine;
				   }
		        		 
			   } else {
				   //read in tokens for startTime and endTime
				   startTime = lineReader.nextInt();
				   endTime = lineReader.nextInt();
				 
				   if (lineReader.hasNext()) { //there are more tokens
					 //  lineReader.close();
					   throw new IllegalArgumentException("Invalid Course format found in file.");
				   } else {
					   Course courseLine = new Course(name, title, section, creditHours, null, enrollmentCap, meetingDays, startTime, endTime);
				
					   //Check if the input instructorId is already within the list of faculty.
					   FacultyDirectory facultyDirectory = RegistrationManager.getInstance().getFacultyDirectory();
					   if (facultyDirectory.getFacultyById(instructorId) != null) {
						   facultyDirectory.getFacultyById(instructorId).getSchedule().addCourseToSchedule(courseLine);
					   }
					
					   lineReader.close();
					   return courseLine;
				   }
			   }
			   
		   } catch (InputMismatchException e) {
			   throw new IllegalArgumentException("InputMistmatchException found.");
		   
		   } catch (NoSuchElementException e) {
			   throw new IllegalArgumentException("NoSuchElementException found");
		   }
	
		   
		   //Remember to close the scanner on all possible paths out of the method - that's not in the pseudocode
		  
		
	}

	/**
     * Writes the given list of Courses to a new file with provided file name
     * @param fileName file to write schedule of Courses to
     * @param courses list of Courses to write
     * @throws IOException if cannot write to file
     */
	public static void writeCourseRecords(String fileName, SortedList<Course> courses)  throws IOException {
		PrintStream fileWriter = new PrintStream(new File(fileName));

		for (int i = 0; i < courses.size(); i++) {
		    fileWriter.println(courses.get(i).toString());
		}

		fileWriter.close();
		
	}

}