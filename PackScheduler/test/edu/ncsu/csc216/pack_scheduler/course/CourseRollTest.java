package edu.ncsu.csc216.pack_scheduler.course;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.pack_scheduler.course.roll.CourseRoll;
import edu.ncsu.csc216.pack_scheduler.user.Student;

/**
 * Tests the CourseRoll class
 */
public class CourseRollTest {

	/**
	 * Tests the constructor and getter for CourseRoll
	 */
	@Test
	public void testConstructorAndGetter() {
		Course c = new Course("CSC216", "Programming Concepts - Java", "001", 4, "sesmith5", 10, "A");
		//CourseRoll roll = new CourseRoll(10); //Update as below
		CourseRoll courseRoll = c.getCourseRoll();
		assertEquals(10, courseRoll.getEnrollmentCap());
		assertEquals(10, courseRoll.getOpenSeats());
		assertThrows(IllegalArgumentException.class,
				() -> new CourseRoll(5, c));
		assertThrows(IllegalArgumentException.class,
				() -> new CourseRoll(251, c));
	}
	
	/**
	 * Tests the enroll and canEnroll methods for CourseRoll
	 */
	@Test
	public void testEnrollandDropAndWaitlist() {
		Course c = new Course("CSC216", "Programming Concepts - Java", "001", 4, "sesmith5", 10, "A");
		//CourseRoll roll = new CourseRoll(10); //Update as below
		CourseRoll courseRoll = c.getCourseRoll();
		Student student = new Student("Brynner", "Parks", "bdparks", "bdparks@ncsu.edu", "pw", 15);
		
		assertTrue(courseRoll.canEnroll(student));
		courseRoll.enroll(student);
		assertEquals(9, courseRoll.getOpenSeats());
		courseRoll.drop(student);
		assertEquals(10, courseRoll.getOpenSeats());
		courseRoll.enroll(student);
		Student student2 = new Student("Brynner", "Parks", "bdparks", "bdparks@ncsu.edu", "pw", 15);
		
		assertThrows(IllegalArgumentException.class,
				() -> courseRoll.enroll(null));
		assertThrows(IllegalArgumentException.class,
				() -> courseRoll.enroll(student2));
		assertThrows(IllegalArgumentException.class,
				() -> courseRoll.drop(null));
	}
	
	/**
	 * test the enroll drop and waitlist functions
	 */
	 @Test
	    public void testEnrollDropAndWaitlist() {
		 	Course c = new Course("CSC216", "Programming Concepts - Java", "001", 4, "sesmith5", 10, "A");
			//CourseRoll roll = new CourseRoll(10); //Update as below
			CourseRoll courseRoll = c.getCourseRoll();
	        // Create students
	        Student student1 = new Student("Brynner", "Parks", "bdparks", "bdparks@ncsu.edu", "pw", 15);
	        Student student2 = new Student("Srikar", "Donepudi", "sdonepu", "sdonepu@ncsu.edu", "pw", 15);
	        Student student3 = new Student("Jane", "Doe", "jdoe", "jdoe@ncsu.edu", "pw", 15);
	        

	        courseRoll.enroll(student1);
	        courseRoll.enroll(student2);
	        
	        assertEquals(8, courseRoll.getOpenSeats());
	        
	        courseRoll.enroll(student3);
	        
	        assertEquals(0, courseRoll.getNumberOnWaitlist());
	        assertFalse(courseRoll.canEnroll(student3));  
	        
	        courseRoll.drop(student1);
	        
	        assertEquals(8, courseRoll.getOpenSeats());
	        
	        assertEquals(0, courseRoll.getNumberOnWaitlist());
	        assertFalse(courseRoll.canEnroll(student3));  
	        
	        courseRoll.drop(student2);
	        assertEquals(9, courseRoll.getOpenSeats());
	        
	        courseRoll.enroll(student1);
	        
	        assertFalse(courseRoll.canEnroll(student3));
	    }
	 


	 /**
	  * Tests dropping from waitlist.
	  */
	@Test
    public void testDropFromWaitlist() {
        Course c = new Course("CSC216", "Programming Concepts - Java", "001", 4, "sesmith5", 10, "A");
        CourseRoll roll = c.getCourseRoll();
        
        for (int i = 0; i < 10; i++) {
            roll.enroll(new Student("Student" + i, "Names" + i, "snames" + i, "snames" + i + "@ncsu.edu", "password", 15));
        }
        
        Student w1 = new Student("Srikar", "Donepudi", "svdonepu", "svdonepu@ncsu.edu", "password", 15);
        Student w2 = new Student("Sandhya", "Sakhamuri", "ssakhamu", "ssakhamu@ncsu.edu", "password", 15);
        Student w3 = new Student("Ishaan", "Venkat", "ivenkat", "ivenkat@ncsu.edu", "password", 15);
        
        roll.enroll(w1);
        roll.enroll(w2);
        roll.enroll(w3);
        
        assertEquals(0, roll.getOpenSeats());
        assertEquals(3, roll.getNumberOnWaitlist());
        
        roll.drop(w2);
        assertEquals(0, roll.getOpenSeats());
        assertEquals(2, roll.getNumberOnWaitlist());
        assertTrue(roll.canEnroll(w2)); 
        assertFalse(roll.canEnroll(w1)); 
        assertFalse(roll.canEnroll(w3));
    }
	
	/**
     * Tests dropping from roll and moving waitlist student to roll
     */
    @Test
    public void testDropFromRollWithWaitlistMove() {
        Course c = new Course("CSC216", "Programming Concepts - Java", "001", 4, "sesmith5", 10, "A");
        CourseRoll roll = c.getCourseRoll();
        
        // Fill the roll
        for (int i = 0; i < 10; i++) {
            roll.enroll(new Student("Student" + i, "Names" + i, "snames" + i, "snames" + i + "@ncsu.edu", "pw", 15));
        }
        
        Student w1 = new Student("Srikar", "donepudi", "sdonepu", "sdonepu@ncsu.edu", "password", 15);
        Student w2 = new Student("Ishaan", "sakhamuri", "isakha", "isakha@ncsu.edu", "password", 15);
        
        roll.enroll(w1);
        roll.enroll(w2);
        
        assertEquals(0, roll.getOpenSeats());
        assertEquals(2, roll.getNumberOnWaitlist());
        
        Student enrolledStudent = new Student("Student0", "Names0", "snames0", "snames0@ncsu.edu", "pw", 15);
        roll.drop(enrolledStudent);
        
        assertEquals(0, roll.getOpenSeats());
        assertEquals(1, roll.getNumberOnWaitlist());
        assertTrue(roll.canEnroll(enrolledStudent));
        assertFalse(roll.canEnroll(w1));
        assertFalse(roll.canEnroll(w2));
    }

	
	
}
