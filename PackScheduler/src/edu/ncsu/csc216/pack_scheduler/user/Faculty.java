/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.user;

import edu.ncsu.csc216.pack_scheduler.user.schedule.FacultySchedule;

/**
 * This class represents a Faculty member with fields  for first name, last name, id, email, password, and max courses. There
 * are also methods to both instantiate objects of the class, modify fields of the object, retrieve fields of the object,
 * return the field contents as a string, check if two objects of the Student class have identical fields and generate hashCodes.
 * 
 * @author Srikar Donepudi(Svdonepu)
 */
public class Faculty extends User {
	/** Is the default value for the maximum number of credits allowed for a students schedule*/
	private int maxCourses;
	/** Is the maximum number of credits allowed for a Faculty's schedule*/
	public static final int MAX_COURSES = 3;
	/** Is the minimum number of credits allowed for a faculty's schedule*/
	public static final int MIN_COURSES = 1;
	/** The local variable for the faculty's schedule */
	private FacultySchedule schedule;
	
	/**
	 * This method assigns values to all of the fields of the Faculty objects by calling each fields setter method.
	 * @param firstName is the first name of the Faculty
	 * @param lastName is the last name of the Faculty
	 * @param id is the id of the Faculty's account
	 * @param email is the email for the Faculty
	 * @param hashPW is the password for the Faculty's account
	 * @param maxCourses is the maximum amount of credit hours that can be added to the Faculty
	 * @throws IllegalArgumentException if any of the setter methods called locally or in superclass
	 *  find that a parameter is invalid
	 */
	public Faculty(String firstName, String lastName, String id, String email, String hashPW, int maxCourses) {
		super(firstName, lastName, id, email, hashPW);
		this.schedule = new FacultySchedule(id);
		setMaxCourses(maxCourses);
	}
	
	/**
	 * This method assigns values to all of the fields of the Faculty objects by calling the other constructor
	 * and inserting a default value for the maxCredits parameter to pass into the other constructor that users the
	 * setter methods for each field.
	 * @param firstName is the first name of the Faculty
	 * @param lastName is the last name of the Faculty
	 * @param id is the id of the Faculty's account
	 * @param email is the email for the Faculty
	 * @param hashPW is the password for the Faculty account
	 * @throws IllegalArgumentException if any of the setter methods called in other constructor
	 *  find that a parameter is invalid
	 */
	public Faculty(String firstName, String lastName, String id, String email, String hashPW) {
		this(firstName, lastName, id, email, hashPW, MAX_COURSES);
	}
	
	/**
	 * This method checks if the parameter value of maxCoursess passed in is within the valid range for
	 * maxCourses values if so the value will be assigned to the Faculty object field maxCourses
	 * @param maxCourses is the value to be assigned to the Faculty object field maxCourses if the value is 
	 * in the valid range of values (1 to 3 inclusive).
	 * @throws IllegalArgumentException if the value of the parameter maxCourses is outside of the
	 * acceptable range (1 to 3 inclusive).
	 */
	public void setMaxCourses(int maxCourses) {
		if (maxCourses < MIN_COURSES || maxCourses > MAX_COURSES) {
			throw new IllegalArgumentException("Invalid max courses");
		}
		else {
			this.maxCourses = maxCourses;
		}
	}
	
	/**
	 * This method returns the value of the Faculty Object field maxCourses.
	 * @return maxCourses, the maximum number of credits the Faculty can have in their schedule
	 */
	public int getMaxCourses() {
		return maxCourses;
	}
	
	/**
	 * Returns the Faculty's schedule.
	 * @return the Faculty's schedule
	 */
	public FacultySchedule getSchedule() {
		return schedule;
	}
	
	/**
	 * Generates a new hashCode for Faculty Object
	 * @return result the completed has code for the Faculty object
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
        int result = super.hashCode();
        result = prime * result + maxCourses;
        return result;
	}

	/**
	 * Compares all fields of each object to check if the other object of the Faculty class is equal
	 * across all fields.
	 * @param obj is the object that will have its fields compared to that of the local Faculty object to see if both objects
	 * are equal
	 * @return true if the Faculty objects are equal meaning every field is identical.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Faculty other = (Faculty) obj;
        return super.equals(other) && maxCourses == other.maxCourses;
	}

	/**
	 * This method will return the fields of the Faculty object in a comma delimited format of
	 * firstName,lastName,id,email,hashedPassword,maxCredits
	 * @return string that is the fields of the Faculty object in a comma delimited format of
	 * firstName,lastName,id,email,hashedPassword,maxCredits
	 */
	@Override
	public String toString() {
		String string = super.toString()  + "," +  maxCourses;
		return string;
	}
	
	/**
	 *  Returns true if the number of scheduled courses is greater than the Faculty’s maxCourses.
	 *  @return true if the number of scheduled courses is more than maxCourses, false otherwise
	 */
	public boolean isOverloaded() {
		return schedule != null && schedule.getNumScheduledCourses() > maxCourses;
	}


}
