package edu.ncsu.csc216.pack_scheduler.course.validator;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.Test;

/**
 * This Class is for testing the InvalidTransitionException Class
 * @author Peter Holt
 */
public class InvalidTransitionExceptionTest {

	/**
	 * This class tests the InvalidTransitionException
	 */
	@Test
	public void testInvalidTransitionException() {
	
		Exception e = new InvalidTransitionException();
		assertEquals("Invalid FSM Transition.", e.getMessage());
		
		Exception e1 = new InvalidTransitionException("Test Message.");
		assertEquals("Test Message.", e1.getMessage());
	}
}
