/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;



/**
 * This Test class is designed to test the functionality of the ConflictException class
 * constructors passing on an exception message to its parent class.
 * 
 * @author Peter Holt
 */
class ConflictExceptionTest {

	/**
	 * Tests whether the ConflictException Constructor correctly passes the 
	 * Exception message to the parent class exception.
	 */
	@Test
	void testConflictExceptionString() {
		ConflictException ce = new ConflictException("Custom exception message");
	    assertEquals("Custom exception message", ce.getMessage());
	}

	/**
	 * Tests whether the second constructor for ConflictException correctly passes on
	 * the generic ConflictException method to the parameterized Constructor to pass to the 
	 * parent class Exception.
	 */
	@Test
	void testConflictException() {
		ConflictException ce = new ConflictException();
	    assertEquals("Schedule conflict.", ce.getMessage());
	}

}
