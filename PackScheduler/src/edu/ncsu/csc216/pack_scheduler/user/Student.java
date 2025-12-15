package edu.ncsu.csc216.pack_scheduler.user;

import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.user.schedule.Schedule;

//import java.lang.Comparable;

/**
 * This class represents a Student with fields  for first name, last name, id, email, password, and max credits. There
 * are also methods to both instantiate objects of the class, modify fields of the object, retrieve fields of the object,
 * return the field contents as a string, check if two objects of the Student class have identical fields and generate hashCodes.
 * @author Peter Holt
 * @author Swara Belur
 */
public class Student extends User implements Comparable<Student> {
	
	/** Is the default value for the maximum number of credits allowed for a students schedule*/
	public static final int MAX_CREDITS = 18;
	/** the maximum number of credits allowed for this student this students schedule*/
	private int maxCredits;
	/** The local variable for the student's schedule */
	private Schedule studentSchedule = new Schedule();

	/**
	 * This method assigns values to all of the fields of the Student objects by calling each fields setter method.
	 * @param firstName is the first name of the student
	 * @param lastName is the last name of the student
	 * @param id is the id of the student's account
	 * @param email is the email for the student
	 * @param hashPW is the password for the student's account
	 * @param maxCredits is the maximum amount of credit hours that can be added to the schedule
	 * @throws IllegalArgumentException if any of the setter methods called locally or in superclass
	 *  find that a parameter is invalid
	 */
	public Student(String firstName, String lastName, String id, String email, String hashPW, int maxCredits) {
		super(firstName, lastName, id, email, hashPW);
		setMaxCredits(maxCredits);
	}
	
	/**
	 * This method assigns values to all of the fields of the Student objects by calling the other constructor
	 * and inserting a default value for the maxCredits parameter to pass into the other constructor that users the
	 * setter methods for each field.
	 * @param firstName is the first name of the student
	 * @param lastName is the last name of the student
	 * @param id is the id of the student's account
	 * @param email is the email for the student
	 * @param hashPW is the password for the student's account
	 * @throws IllegalArgumentException if any of the setter methods called in other constructor
	 *  find that a parameter is invalid
	 */
	public Student(String firstName, String lastName, String id, String email, String hashPW) {
		this(firstName, lastName, id, email, hashPW, MAX_CREDITS);
	}
	
	/**
	 * This method returns the value of the Student Object field maxCredits
	 * @return maxCredits, the maximum number of credits the student can have in their schedule
	 */
	public int getMaxCredits() {
		return maxCredits;
	}

	/**
	 * This method checks if the parameter value of maxCredits passed in is within the valid range for
	 * maxCredits values if so the value will be assigned to the Student object field maxCredits
	 * @param maxCredits is the value to be assigned to the Student object field maxCredits if the value is 
	 * in the valid range of values (3 to 18 inclusive).
	 * @throws IllegalArgumentException if the value of the parameter maxCredits is outside of the
	 * acceptable range (3 to 18 inclusive).
	 */
	public void setMaxCredits(int maxCredits) {
		if (maxCredits < 3 || maxCredits > MAX_CREDITS) {
			throw new IllegalArgumentException("Invalid max credits");
		}
		else {
			this.maxCredits = maxCredits;
		}
	}
	
	/**
	 * Returns the student's schedule.
	 * @return the student's schedule
	 */
	public Schedule getSchedule() {
		return studentSchedule;
	}
	
	/**
	 * Determines whether a course can be added to the student's schedule. 
	 * The validation checks for null values, duplicate courses, scheduling conflicts, 
	 * and whether the student has enough available credits.
	 * @param course the course to be validated for addition to the student's schedule
	 * @return true if the course can be added, false otherwise
	 */
	public boolean canAdd(Course course) {
	    return studentSchedule.canAdd(course) && studentSchedule.getScheduleCredits() + course.getCredits() <= maxCredits;	    
	}
	
	/**
	 * This helper method is used in the if statements of setter methods it is for checking whether
	 * a string is either null or an empty string if the string is either null or an empty string, 
	 * the method will return true.
	 * @param string is the String that will be checked to see if it is either null or an empty string
	 * @return true if the string parameter is either null or an empty string
	 */
	boolean nullOrEmpty(String string) {
		return string == null || "".equals(string);
	}

	/**
	 * Generates a new hashCode for Student Object
	 * @return result the completed has code for the Student object
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = super.hashCode();
		result = prime * result + maxCredits;
		
		return result;
	}

	/**
	 * Compares all fields of each object to check if the other object of the Student class is equal
	 * across all fields.
	 * @param obj is the object that will have its fields compared to that of the local Student object to see if both objects
	 * are equal
	 * @return true if the Student objects are equal meaning every field is identical.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		
		Student other = (Student) obj;
		return super.equals(other) && maxCredits == other.maxCredits;
	}

	/**
	 * This method will return the fields of the Student object in a comma delimited format of
	 * firstName,lastName,id,email,hashedPassword,maxCredits
	 * @return string that is the fields of the Student object in a comma delimited format of
	 * firstName,lastName,id,email,hashedPassword,maxCredits
	 */
	@Override
	public String toString() {
		String string = super.toString()  + "," +  maxCredits;
		return string;
	}

	/**
	 * Compares last name, first name, and unity ID alphabetically
	 * @param s is the User to be compared to the local User object
	 * @return -1 if parameter User Object is later in alphabet than local User Object,
	 * 0 If the are equal order, and 1 if the Local object is later in alphabetical order
	 * @throws NullPointerException if the passed parameter is null
	 */
	@Override
	public int compareTo(Student s) {
		
		
		for(int i = 0; i < super.getLastName().length() && i < s.getLastName().length(); i++) {
			if (this.getLastName().charAt(i) < s.getLastName().charAt(i)) return -1;
			if(this.getLastName().charAt(i) > s.getLastName().charAt(i)) return 1;
		}
		
		
		if(this.getLastName().length() < s.getLastName().length()) return -1;
		if(this.getLastName().length() > s.getLastName().length()) return 1;
		
		
		for(int i = 0; i < this.getFirstName().length() && i < s.getFirstName().length(); i++) {
			if(this.getFirstName().charAt(i) < s.getFirstName().charAt(i)) return -1;
			if(this.getFirstName().charAt(i) > s.getFirstName().charAt(i)) return 1;
		}
		
		
		if(this.getFirstName().length() < s.getFirstName().length()) return -1;
		if(this.getFirstName().length() > s.getFirstName().length()) return 1;
		
		
		for(int i = 0; i < this.getId().length() && i < s.getId().length(); i++) {
			if(this.getId().charAt(i) < s.getId().charAt(i)) return -1;
			if(this.getId().charAt(i) > s.getId().charAt(i)) return 1;
		}
		
		
		if(this.getId().length() < s.getId().length()) return -1;
		if(this.getId().length() > s.getId().length()) return 1;
		
		return 0;
		
	}


}
