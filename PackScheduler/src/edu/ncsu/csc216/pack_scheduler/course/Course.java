/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course;

import edu.ncsu.csc216.pack_scheduler.course.roll.CourseRoll;
import edu.ncsu.csc216.pack_scheduler.course.validator.CourseNameValidator;
import edu.ncsu.csc216.pack_scheduler.course.validator.InvalidTransitionException;

/**
 * This class is a subclass of the Activity superClass, it creates Course objects with two constructors. 
 * This allows for managing the Course and corresponding fields that will appear in the WolfScheduler application.
 * Each local field has its own getters and setters along with equals and isDuplicate methods
 * to compare Course objects with different levels of specificity.
 * Course also has the ability to generate hashCodes for objects of the class as well as a 
 * toString method that returns all fields of the Course in a string, and two methods that generate
 * string Arrays for the display of object fields in either short or long form.
 * 
 * @author Peter Holt
 */
public class Course extends Activity implements Comparable<Course> {
	/** Course's name. */
	private String name;
	/** Course's section. */
	private String section;
	/** Course's credit hours */
	private int credits;
	/** Course's instructor */
	private String instructorId;
	/** The roll of Student's in the Course */
	private CourseRoll roll;
	
	//	/** The minimum Course name length in characters */
	//	private static final int MIN_NAME_LENGTH = 5;
	//	/** The maximum Course name length in character */
	//	private static final int MAX_NAME_LENGTH = 8;
	//	/**
	//	 * The minimum Letter count that should be at the beginning of the Course name
	//	 */
	//	private static final int MIN_LETTER_COUNT = 1;
	//	/**
	//	 * The maximum number of letters that should be at the beginning of the Course
	//	 * name
	//	 */
	//	private static final int MAX_LETTER_COUNT = 4;
	//	/** The number of digits the Course name should end with */
	//	private static final int DIGIT_COUNT = 3;
	/** The number of digits that should be in the Course section number */
	private static final int SECTION_LENGTH = 3;
	/** The maximum number of credit hours a Course can be worth */
	private static final int MAX_CREDITS = 5;
	/** The minimum number of credit hours a course should be worth */
	private static final int MIN_CREDITS = 1;
	/** Validator for the Course */
	private CourseNameValidator validator = new CourseNameValidator();


	/**
	 * Constructs a Course object with values for all fields by calling on Activity() superclass constructor
	 * and local setter methods.
	 * 
	 * @param name          name of Course
	 * @param title         title of Course
	 * @param section       section of Course
	 * @param credits       credit hours for Course
	 * @param instructorId  instructor's unity id
	 * @param enrollmentCap the max amount of Students that can be enrolled
	 * @param meetingDays   meeting days for Course as series of chars
	 * @param startTime     start time for Course
	 * @param endTime       end time for Course
	 * @throws IllegalArgumentException from the setter methods and super class constructor called 
	 * if any of the parameters have an invalid value or format.
	 */
	public Course(String name, String title, String section, int credits, String instructorId, int enrollmentCap, String meetingDays,
			int startTime, int endTime) {
		super(title, meetingDays, startTime, endTime);
		setName(name);
		setSection(section);
		setCredits(credits);
		setInstructorId(instructorId);
		roll = new CourseRoll(enrollmentCap, this);
	}

	/**
	 * Creates a Course with the given name, title, section, credits, instructorId,
	 * and meetingDays for courses that are arranged but do not yet have start and
	 * end times for the Course. startTime and endTime are assigned a value of
	 * zero.This constructor calls the constructor that uses parameters for all
	 * fields.
	 * 
	 * @param name          name of Course
	 * @param title         title of Course
	 * @param section       section of Course
	 * @param credits       credit hours for Course
	 * @param instructorId  instructor's unity id
	 * @param enrollmentCap the max amount of Students that can be enrolled
	 * @param meetingDays   meeting days for Course as series of chars
	 * @throws IllegalArgumentException from the setter methods and super class constructor via the other constructor 
	 * that is called by this one if any of the parameters have an invalid value or format.
	 */
	public Course(String name, String title, String section, int credits, String instructorId, int enrollmentCap, String meetingDays) {
		this(name, title, section, credits, instructorId, enrollmentCap, meetingDays, 0, 0);
	}

	/**
	 * Returns the course name
	 * 
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the Course's name with error checking of the format of the name parameter
	 * If the name is null, has a length less than MIN_NAME_LENGTH or more
	 * than MAX_NAME_LENGTH, does not contain a space between letter characters and number
	 * characters, has less than MIN_LETTER_COUNT or more than MAX_LETTER_COUNT letter number of characters,
	 * and not exactly three trailing digit characters, an IllegalArgumentException is thrown.
	 * 
	 * @param name the name to assign to the local field name
	 * @throws IllegalArgumentException if the name parameter is invalid,If the name is null, has a length less than MIN_NAME_LENGTH or more
	 * than MAX_NAME_LENGTH, does not contain a space between letter characters and number
	 * characters, has less than MIN_LETTER_COUNT or more than MAX_LETTER_COUNT letter number of characters,
	 * and not exactly three trailing digit characters, an IllegalArgumentException is thrown.
	 */
	private void setName(String name) {
		// Throw exception if the name is null or empty
		if (name == null || "".equals(name)) {
			throw new IllegalArgumentException("Invalid course name.");
		}
		try {
			if (validator.isValid(name)) {
				this.name = name;		
			}
			else throw new IllegalArgumentException("Invalid course name.");
		} catch (InvalidTransitionException e) { throw new IllegalArgumentException("Invalid course name."); }
	}

	/**
	 * Returns the section of the course
	 * 
	 * @return the section
	 */
	public String getSection() {
		return section;
	}

	/**
	 * Sets the section of the course
	 * 
	 * @param section the section to set
	 * @throws IllegalArgumentException if the section parameter is null, less than
	 * 3 characters or the characters in section are not digits
	 */
	public void setSection(String section) {
		if (section == null || section.length() != SECTION_LENGTH) {
			throw new IllegalArgumentException("Invalid section.");
		}
		for (int i = 0; i < section.length(); i++) {
			if (!Character.isDigit(section.charAt(i))) {
				throw new IllegalArgumentException("Invalid section.");
			}
		}
		this.section = section;
	}

	/**
	 * Returns the number of credit hours for the course
	 * 
	 * @return the credits
	 */
	public int getCredits() {
		return credits;
	}

	/**
	 * Sets the number of credit hours for the course
	 * 
	 * @param credits the credits to set
	 * @throws IllegalArgumentException if the credit parameter is out of bounds
	 * of the acceptable values from MIN_CREDITS to MAX_CREDITS inclusive
	 */
	public void setCredits(int credits) {
		if (credits > MAX_CREDITS || credits < MIN_CREDITS) {
			throw new IllegalArgumentException("Invalid credits.");
		}
		this.credits = credits;
	}

	/**
	 * Returns the Id of the instructor for the course
	 * 
	 * @return the instructorId
	 */
	public String getInstructorId() {
		return instructorId;
	}

	/**
	 * Sets the instructor id for the course equal to the instructor's unity id
	 * 
	 * @param instructorId the instructor's unity id to set to the local field instructorId
	 * @throws IllegalArgumentException if instructorId parameter id null or empty
	 */
	public void setInstructorId(String instructorId) {
		if ("".equals(instructorId)) {
			throw new IllegalArgumentException("Invalid instructor id.");
		}
		this.instructorId = instructorId;
	}
	
	/**
	 * Gets the Course's roll of Student's
	 * @return the roll
	 */
	public CourseRoll getCourseRoll() {
		return roll;
	}

	/**
	 * This method overrides the setMeetingDaysAndTime method of the super class
	 * "Activity" and adds error checking for invalid entries for the parameters and
	 * if the parameters are valid the are passed to the super class method of the same name
	 * for further error checking of the parameters passed.
	 * @param meetingDays are the days of the week that the course will meet
	 * @param startTime is the time that the course will start 
	 * @param endTime is the time that the Course will end
	 * @throws IllegalArgumentException if the meeting days are in conflict with the start and
	 * end times meaning when the Course is arranged but still has meeting times listed. IAE also thrown if the
	 * startTime is after the endTime for the Course. IAE will also be thrown by 
	 * the super class's setMeetingDaysAndTime() method if the start and end times are out of bounds
	 * for acceptable value range for military times.
	 * 
	 */
	@Override
	public void setMeetingDaysAndTime(String meetingDays, int startTime, int endTime) {
		if (meetingDays == null || "".equals(meetingDays)) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		} else if ("A".equals(meetingDays)) { // Arranged
			if (startTime != 0 || endTime != 0) {
				throw new IllegalArgumentException("Invalid meeting days and times.");
				// set meetingDays to the parameter; startTime and endTime to 0
			}


		} else if (!((endTime - startTime) > 0)) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}

		// otherwise not arranged

		int mondayCount = 0;
		int tuesdayCount = 0;
		int wednesdayCount = 0;
		int thursdayCount = 0;
		int fridayCount = 0;
		int arrangeCount = 0;

		// increment weekday letter counter if you find the letter
		for (int i = 0; i < meetingDays.length(); i++) {
			if ('M' == meetingDays.charAt(i)) {
				mondayCount += 1;
			} else if ('T' == meetingDays.charAt(i)) {
				tuesdayCount += 1;
			} else if ('W' == meetingDays.charAt(i)) {
				wednesdayCount += 1;
			} else if ('H' == meetingDays.charAt(i)) {
				thursdayCount += 1;
			} else if ('F' == meetingDays.charAt(i)) {
				fridayCount += 1;
			} else if ('A' == meetingDays.charAt(i)) {
				arrangeCount += 1;
			} else {
				throw new IllegalArgumentException("Invalid meeting days and times.");
			}
		}

		// throw exception if any weekday letter counts are more than one // checks for
		// duplicates
		if (mondayCount > 1 || tuesdayCount > 1 || wednesdayCount > 1 || thursdayCount > 1 || fridayCount > 1
				|| arrangeCount > 1 || arrangeCount >= 1 && meetingDays.length() > 1) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}

		super.setMeetingDaysAndTime(meetingDays, startTime, endTime);
	}

	/**
	 * Generates a hashCode for the Course Object by calling the super class hashCode method
	 * and adding additional code generated from local fields.
	 * @return result, the completed hashCode generated from the object field values
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + credits;
		result = prime * result + ((instructorId == null) ? 0 : instructorId.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result + ((section == null) ? 0 : section.hashCode());
		return result;
	}

	/**
	 * This method Checks if the the parameter object and the local Course object are equal
	 * by comparing the name and section fields of the objects to make sure that they are identical, if so
	 * the method returns true.
	 * @param obj is the object that will have its fields compared to the local Course Object
	 * @return true if equal (if the fields of the parameter object are identical to those of the local Course object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		Course other = (Course) obj;
		if (credits != other.credits)
			return false;
		if (instructorId == null) {
			if (other.instructorId != null)
				return false;
		} else if (!instructorId.equals(other.instructorId))
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		if (section == null) {
			if (other.section != null)
				return false;
		} else if (!section.equals(other.section))
			return false;
		return true;

	}

	/**
	 * Returns a comma separated value String of all Course fields.
	 * 
	 * @return String representation of Course
	 */
	@Override
	public String toString() {
		if ("A".equals(getMeetingDays())) {
			return name + "," + getTitle() + "," + section + "," + credits + "," + instructorId + "," + roll.getEnrollmentCap() + "," + getMeetingDays();
		}
		return name + "," + getTitle() + "," + section + "," + credits + "," + instructorId + "," + roll.getEnrollmentCap() + "," + getMeetingDays() + ","
		+ getStartTime() + "," + getEndTime();
	}

	/**
	 * This method creates and returns a String array of length 4 containing all of the information needed to populate a line in the course catalog 
	 * or student schedule table.
	 * @return shortDisplay a String array of length 4 (name, section, title, meetingString) containing all of the information 
	 * needed to populate a line in the course catalog for student schedule.
	 */
	public String[] getShortDisplayArray() {
		String[] shortDisplay = new String[5];
		shortDisplay[0] = this.name;
		shortDisplay[1] = this.section;
		shortDisplay[2] = getTitle();
		shortDisplay[3] = getMeetingString();
		shortDisplay[4] = "" + roll.getOpenSeats();

		return shortDisplay;

	}

	/**
	 * This method creates and returns a String array of length 7 containing all of the information needed to populate a line in the Final Schedule
	 * table.
	 * @return longDisplay a String array of length 7 (name, section, title, credits, instructorId, meetingString) containing all 
	 * of the information needed to populate a line in the Final Schedule table.
	 */
	public String[] getLongDisplayArray() {
		String[] longDisplay = new String[7];
		longDisplay[0] = this.name;
		longDisplay[1] = this.section;
		longDisplay[2] = getTitle();
		longDisplay[3] = this.credits + "";
		longDisplay[4] = this.instructorId;
		longDisplay[5] = getMeetingString();
		longDisplay[6] = "";

		return longDisplay;
	}

	/**
	 * This method checks if the given Activity parameter is a duplicate of the local Course object
	 * by first checking if the Activity is an instance of Course and then if it has the same name as
	 * the local Course
	 * @param potentialCourse is the Activity object that will be checked to see if it is a duplicate
	 * @return true if the Activity is both a Course and shares the same name as the local Course object
	 */
	public boolean isDuplicate(Activity potentialCourse) {
		if(potentialCourse instanceof Course) {
			Course courseParam = (Course) potentialCourse;
			if(name.equals(courseParam.getName()) && section.equals(courseParam.getSection())){
				return true;
			}
		}
		return false;

	}

	/**
	 * Overrides the default compareTo method. Returns 1 if the reference is 
	 * "greater than" the parameter, meaning later in the alphabet. Compares name
	 * then section. Returns 0 if name and section are the same.
	 * @return 0 if the same, 1 if the reference is greater, and -1 otherwise
	 */
	@Override
	public int compareTo(Course o) {
		// check name
		for(int i = 0; i < this.name.length() && i < o.name.length(); i++) {
			if(this.name.charAt(i) < o.name.charAt(i)) {
				return -1;
			}
			if(this.name.charAt(i) > o.name.charAt(i)) {
				return 1;
			}
		}
		// check section
		for(int i = 0; i < this.section.length() && i < o.section.length(); i++) {
			if(this.section.charAt(i) < o.section.charAt(i)) {
				return -1;
			}
			if(this.section.charAt(i) > o.section.charAt(i)) {
				return 1;
			}
		}
		return 0;
	}







}
