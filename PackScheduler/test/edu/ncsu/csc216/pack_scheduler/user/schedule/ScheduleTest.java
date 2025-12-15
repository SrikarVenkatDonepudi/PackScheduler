package edu.ncsu.csc216.pack_scheduler.user.schedule;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.pack_scheduler.course.Course;

/**
 * Tests the Schedule class
 */
public class ScheduleTest {

	/**
	 * Tests the constructor and getters/setters
	 */
	@Test
	public void testConstructorGetters() {
		Schedule schedule = new Schedule();
		assertEquals("My Schedule", schedule.getTitle());
		assertArrayEquals(new String[0][0], schedule.getScheduledCourses());
	}
	
	/**
	 * Tests the setTitle method
	 */
	@Test
	public void testSetter() {
		Schedule schedule = new Schedule();
		schedule.setTitle("Different Schedule");
		assertEquals("Different Schedule", schedule.getTitle());
		schedule.setTitle("Another Different Schedule");
		assertEquals("Another Different Schedule", schedule.getTitle());
		Exception e = assertThrows(IllegalArgumentException.class, () -> schedule.setTitle(null));
	    assertEquals("Title cannot be null.", e.getMessage());
	}
	
	/**
	 * Tests adding Courses to schedule and removing them
	 * as well as clearing the schedule
	 */
	@Test
	public void testAddCourseToScheduleAndRemoveCourseFromSchedule() {
		Schedule schedule = new Schedule();
		Course course1 = new Course("CSC230", "C and Software Tools", "003", 3, "bdparks", 15, "MW", 1015, 1130);
		Course course2 = new Course("CSC316", "Data Structure and Algorithms", "001", 3, "jtking", 15, "TH", 1145, 1300);
		Course course3 = new Course("ST370", "Probability and Statistics", "004", 3, "shamrick", 15, "MW", 1200, 1315);
		assertTrue(schedule.addCourseToSchedule(course1));
		assertTrue(schedule.addCourseToSchedule(course2));
		assertTrue(schedule.addCourseToSchedule(course3));
		
		String[][] expectedArray = new String[3][5];
		expectedArray[0][0] = "CSC230";
		expectedArray[0][1] = "003";
		expectedArray[0][2] = "C and Software Tools";
		expectedArray[0][3] = "MW 10:15AM-11:30AM";
		expectedArray[0][4] = "15";
		
		expectedArray[1][0] = "CSC316";
		expectedArray[1][1] = "001";
		expectedArray[1][2] = "Data Structure and Algorithms";
		expectedArray[1][3] = "TH 11:45AM-1:00PM";
		expectedArray[1][4] = "15";
		
		expectedArray[2][0] = "ST370";
		expectedArray[2][1] = "004";
		expectedArray[2][2] = "Probability and Statistics";
		expectedArray[2][3] = "MW 12:00PM-1:15PM";
		expectedArray[2][4] = "15";
		
		assertArrayEquals(expectedArray, schedule.getScheduledCourses());
		Course course2Duplicate = new Course("CSC316", "Data Structure and Algorithms", "001", 3, "prflake", 15, "MW", 1430, 1545);
		Exception e = assertThrows(IllegalArgumentException.class, () -> schedule.addCourseToSchedule(course2Duplicate));
	    assertEquals("You are already enrolled in CSC316", e.getMessage());
	    Course course3Overlap = new Course("CSC116", "Intro to Java", "002", 3, "pdbark", 15, "TH", 1300, 1415);
		Exception e2 = assertThrows(IllegalArgumentException.class, () -> schedule.addCourseToSchedule(course3Overlap));
	    assertEquals("The course cannot be added due to a conflict.", e2.getMessage());
	    
	    assertTrue(schedule.removeCourseFromSchedule(course1));
	    String[][] expectedArray2 = new String[2][5];
	    expectedArray2[0][0] = "CSC316";
		expectedArray2[0][1] = "001";
		expectedArray2[0][2] = "Data Structure and Algorithms";
		expectedArray2[0][3] = "TH 11:45AM-1:00PM";
		expectedArray2[0][4] = "15";
		
		expectedArray2[1][0] = "ST370";
		expectedArray2[1][1] = "004";
		expectedArray2[1][2] = "Probability and Statistics";
		expectedArray2[1][3] = "MW 12:00PM-1:15PM";
		expectedArray2[1][4] = "15";
		
		assertArrayEquals(expectedArray2, schedule.getScheduledCourses());
		
		Course course4 = new Course("MA141", "Calculus 1", "001", 3, "bdparks", 15, "MW", 1000, 1115);
		assertFalse(schedule.removeCourseFromSchedule(course4));
		assertArrayEquals(expectedArray2, schedule.getScheduledCourses());
		
		schedule.resetSchedule();
		assertArrayEquals(new String[0][0], schedule.getScheduledCourses());
		
	}
}
