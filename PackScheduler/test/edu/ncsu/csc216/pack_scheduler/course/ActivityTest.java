/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;







/**
 * This class Tests the functionality of the Activity Abstract class.
 * 
 * @author Peter Holt
 */
class ActivityTest {
	
	

	/**
	 * Tests if the exception is throw for two Activities with the same time slot but on different days
	 * where there should be no conflict.
	 */
	@Test
	void testCheckConflict() {
		Activity a1 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
		Activity a2 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "TH", 1330, 1445);

		assertDoesNotThrow(() -> a1.checkConflict(a2));
		assertDoesNotThrow(() -> a2.checkConflict(a1));
		
	}
	
	/**
	 * Tests if Two Activities with the same time slot throws a ConflictException when the Activities
	 * share a day and a time slot that makes them in conflict with each other.
	 */
	@Test
	public void testCheckConflictWithConflict() {
	    Activity a1 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
	    Activity a2 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "M", 1330, 1445);
		
	    Exception e1 = assertThrows(ConflictException.class, () -> a1.checkConflict(a2));
	    assertEquals("Schedule conflict.", e1.getMessage());
		
	    Exception e2 = assertThrows(ConflictException.class, () -> a2.checkConflict(a1));
	    assertEquals("Schedule conflict.", e2.getMessage());
	}
	
	/**
	 * Tests if Two Activities with the same time slot throws a ConflictException when the Activities
	 * share days and the have overlapping time slots which should be a conflict.
	 */
	@Test
	public void testCheckConflict2() {
	    Activity a1 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "TH", 1445, 1530);
	    Activity a2 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "TH", 1330, 1445);
		
	    Exception e1 = assertThrows(ConflictException.class, () -> a1.checkConflict(a2));
	    assertEquals("Schedule conflict.", e1.getMessage());
		
	    Exception e2 = assertThrows(ConflictException.class, () -> a2.checkConflict(a1));
	    assertEquals("Schedule conflict.", e2.getMessage());
	}

	/**
	 * Tests if Two Activities with overlapping time slots throws a ConflictException when the Activities
	 * share same days and the have overlapping time slots which should be a conflict.
	 */
	@Test
	public void testCheckConflict3() {
	    Activity a1 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
	    Activity a2 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1445, 1530);
		
	    Exception e1 = assertThrows(ConflictException.class, () -> a1.checkConflict(a2));
	    assertEquals("Schedule conflict.", e1.getMessage());
		
	    Exception e2 = assertThrows(ConflictException.class, () -> a2.checkConflict(a1));
	    assertEquals("Schedule conflict.", e2.getMessage());

	}
	
	/**
	 * Tests if Two Activities with overlapping time slots throws a ConflictException when the Activities
	 * share a single day and the have overlapping time slots which should be a conflict.
	 */
	@Test
	public void testCheckConflict7() {
	    Activity a1 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
	    Activity a2 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "W", 1400, 1430);
		
	    Exception e1 = assertThrows(ConflictException.class, () -> a1.checkConflict(a2));
	    assertEquals("Schedule conflict.", e1.getMessage());
		
	    Exception e2 = assertThrows(ConflictException.class, () -> a2.checkConflict(a1));
	    assertEquals("Schedule conflict.", e2.getMessage());

	}
	
	/**
	 * Tests if Two Activities with overlapping time slots throws a ConflictException when the Activities
	 * share a single day and the have overlapping time slots which should be a conflict.
	 */
	@Test
	public void testCheckConflict8() {
	    Activity a1 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "W", 1400, 1430);
	    Activity a2 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
		
	    Exception e1 = assertThrows(ConflictException.class, () -> a1.checkConflict(a2));
	    assertEquals("Schedule conflict.", e1.getMessage());
		
	    Exception e2 = assertThrows(ConflictException.class, () -> a2.checkConflict(a1));
	    assertEquals("Schedule conflict.", e2.getMessage());

	}
	
	/**
	 * Tests the Activity's equal method
	 */
	@Test
	public void testEquals() {
		Activity equalActivity = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
	    Activity equalActivity2 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
	    Activity a1 = new Course("CSC215", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
	    Activity a2 = new Course("CSC216", "Softwar Development Fundamentals", "001", 3, "sesmith5", 15, "MW", 1330, 1445);
	    Activity a3 = new Course("CSC216", "Software Development Fundamentals", "002", 3, "sesmith5", 15, "MW", 1330, 1445);
	    Activity a4 = new Course("CSC216", "Software Development Fundamentals", "001", 4, "sesmith5", 15, "MW", 1330, 1445);
	    Activity a5 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith", 15, "MW", 1330, 1445);
	    Activity a6 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "M", 1330, 1445);
	    Activity a7 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "M", 1345, 1445);
	    Activity a8 = new Course("CSC216", "Software Development Fundamentals", "001", 3, "sesmith5", 15, "M", 1330, 1500);
	    assertEquals(equalActivity, equalActivity2);
	    assertNotEquals(equalActivity, a1);
	    assertNotEquals(equalActivity, a2);
	    assertNotEquals(equalActivity, a3);
	    assertNotEquals(equalActivity, a4);
	    assertNotEquals(equalActivity, a5);
	    assertNotEquals(equalActivity, a6);
	    assertNotEquals(equalActivity, a7);
	    assertNotEquals(equalActivity, a8);
	}
	
}
