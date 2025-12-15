package edu.ncsu.csc216.pack_scheduler.course.roll;

import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.user.Student;
import edu.ncsu.csc216.pack_scheduler.util.ArrayQueue;
import edu.ncsu.csc216.pack_scheduler.util.LinkedAbstractList;

/**
 * Represents a course roll that maintains a list of enrolled students.
 * The CourseRoll uses a custom LinkedAbstractList to store students.
 * The class provides functionality for enrolling and dropping students. When enrolling,
 * the student is added to the end of the roll.
 * 
 * @author Brynner Parks
 */
public class CourseRoll {

    /** The enrollment capacity for this course roll. */
    private int enrollmentCap;
    
    /** The minimum enrollment capacity allowed. */
    private static final int MIN_ENROLLMENT = 10;
    
    /** The maximum enrollment capacity allowed. */
    private static final int MAX_ENROLLMENT = 250;
    
    /** The list of students enrolled in the course. */
    private LinkedAbstractList<Student> roll;
    
    /**The list of students in the waitlist */
    private ArrayQueue<Student> waitlist;
    
    /**Maximum waitlist capacity.*/
    public static final int WAITLIST_CAPACITY = 10;
    
    /**The course associated with this roll.*/
    private Course course;

    /**
     * This method Constructs a new CourseRoll Object with the specified enrollment capacity.
     * This constructor initializes an empty roll and sets the enrollment capacity.
     * 
     * 
     * @param enrollmentCap the enrollment capacity to set
     * @param course the course that this waitlist is for
     * @throws IllegalArgumentException if the enrollmentCap is less than MIN_ENROLLMENT,
     * greater than MAX_ENROLLMENT, or less than the number of currently enrolled students
     * or if Course parameter is null
     */
	public CourseRoll(int enrollmentCap, Course course) {
		if(course == null) {
			throw new IllegalArgumentException("");
		}
		setEnrollmentCap(enrollmentCap);
		this.course = course;
		this.roll = new LinkedAbstractList<Student>(enrollmentCap);
		this.waitlist = new ArrayQueue<Student>(WAITLIST_CAPACITY);
	}

	/**
	 * Returns the enrollment capacity of the Course
	 * 
	 * @return the enrollmentCap
	 */
	public int getEnrollmentCap() {
		return enrollmentCap;
	}

	/**
	 * Sets the enrollment capacity to the passed in enrollment capacity
	 * 
	 * @param enrollmentCap the enrollmentCap to set
	 * @throws IllegalArgumentException if the enrollmentCap is out of range or 
	 * less than the current enrollment size, is thrown with the message "Invalid enrollment cap."
	 */
	public void setEnrollmentCap(int enrollmentCap) {
		if (enrollmentCap < MIN_ENROLLMENT || enrollmentCap > MAX_ENROLLMENT || 
				(roll != null && roll.size() != 0 && enrollmentCap < roll.size())) {
			throw new IllegalArgumentException("Invalid enrollment cap.");
		}
		this.enrollmentCap = enrollmentCap;
		if(roll != null) {
			roll.setCapacity(enrollmentCap);
		}
	}

	 /**
     * Enrolls the specified student into the Course. Calls canEnroll() method
     * to determine if the student can be enrolled if not is throws an IAE. An IAE is also thrown
     * if the attempt to add the student to the roll is unsuccessful.
     * 
     * @param student the student to enroll
     * @throws IllegalArgumentException if the student is null, the course is full, the student is already enrolled,
     * or if the student cannot be added to the course. canEnroll() is called to determine if the student
     * object passed in is null or if the course is full. If not IAE is thrown with message "Cannot enroll this student."
     * if an error occurs when attempting to add the student to the roll an IAE is thrown with the message "Student cannot enroll in the course."
     */
	public void enroll(Student student) {
		if (!canEnroll(student)) {
	        throw new IllegalArgumentException("Cannot enroll this student.");
	    }

		if(roll.size() < enrollmentCap) {
			try {
			roll.add(roll.size(), student);
		    } catch(Exception e) {
			throw new IllegalArgumentException("Student cannot enroll in the course.");
		    }
		} else {
			if(waitlist.size() < WAITLIST_CAPACITY) {
				try{ 
					waitlist.enqueue(student);
				} catch (Exception e) {
					throw new IllegalArgumentException("Student cannot enroll in the course.");
				}
			} else {
				throw new IllegalArgumentException("Student cannot enroll in the course.");
			}
		}
			
		
	}

	 /**
     * Drops the specified student from the course.
     * The student is removed from the roll in the process.
     * 
     * @param student the student to drop from the roll
     * @throws IllegalArgumentException if the student is null or if the student cannot be dropped from the course
     * IAE has the message "Student cannot be dropped from the Course."
     */
	public void drop(Student student) {
	    if (student == null) {
	        throw new IllegalArgumentException("Invalid student.");
	    }
	    
	    for (int i = 0; i < roll.size(); i++) {
	        if (student.equals(roll.get(i))) {
	            roll.remove(i); 
	            if (!waitlist.isEmpty()) {
	                Student waitlistedStudent = waitlist.dequeue();
	                try {
	                roll.add(roll.size(), waitlistedStudent); 
	                if (course != null) { 
	                        waitlistedStudent.getSchedule().addCourseToSchedule(course);
	                    }   
	                } catch (IllegalArgumentException e) {
	                       waitlist.enqueue(waitlistedStudent);
	                    }
	                
	            }
	            return;
	        }
	    }
	    
	    ArrayQueue<Student> temp = new ArrayQueue<>(WAITLIST_CAPACITY);
	    while (!waitlist.isEmpty()) {
	        Student s = waitlist.dequeue();
	        if (!s.equals(student)) {
	            temp.enqueue(s);
	        }
	    }
	    while (!temp.isEmpty()) {
	        waitlist.enqueue(temp.dequeue());
	    }
	}

	/**
     * Returns the number of open seats available in the course.
     * This is calculated as the difference between the enrollment capacity
     * and the number of enrolled students.
     * 
     * @return the number of open seats
     */
	public int getOpenSeats() {
		return enrollmentCap - roll.size();
	}

	/**
     * Determines whether the specified student can be enrolled in the course.
     * Returns false if the student object is null, if there are no open seats,
     * or if this student is already in the roll. Returns true if none of these
     * are the case.
     * 
     * @param student The student Object that this method will use to check if they can be enrolled
     * @return  Returns false if the student object is null, if there are no open seats,
     * or if this student is already in the roll. Returns true if none of these
     * are the case.
     */
	public boolean canEnroll(Student student) {
		if (student == null) {
	        return false;
	    }
	    for (int i = 0; i < roll.size(); i++) {
	        if (student.equals(roll.get(i))) {
	            return false;
	        }
	    }
	    ArrayQueue<Student> temp = new ArrayQueue<Student>(WAITLIST_CAPACITY);
        boolean isInWaitlist = false;
        while (!waitlist.isEmpty()) {
            Student s = waitlist.dequeue();
            if (s.equals(student)) {
                isInWaitlist = true;
            }
            temp.enqueue(s);
        }
        while (!temp.isEmpty()) {
            waitlist.enqueue(temp.dequeue());
        }
        if (isInWaitlist) {
            return false;
        }
        return getOpenSeats() > 0 || waitlist.size() < WAITLIST_CAPACITY;
	}
	    
	/**
	 * Getter for the size of the waitlist.
	 * 
	 * @return the waitlist size
	 */
	public int getNumberOnWaitlist() {
		return waitlist.size();
	}
}

