package edu.ncsu.csc216.pack_scheduler.course.validator;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.Test;

import edu.ncsu.csc216.pack_scheduler.course.validator.CourseNameValidator.State;

/**
 * This Class Tests the Course Name Validator FSM And its isValid() Method
 * @author Peter Holt & Ian Patrick
 */
public class CourseNameValidatorTest {

	/**
	 * This class tests the CourseNameValidator
	 */
	@Test
	public void testIsValid() {
		CourseNameValidator validator = new CourseNameValidator();

		
		try {
			assertFalse(validator.isValid(""));
		} catch (InvalidTransitionException e) {
			fail("Empty string should not throw an exception, just return false.");
		}

		try {
			assertFalse(validator.isValid("A"));
			State s = validator.getCurrentState();
			assertFalse(validator.isValid("AA"));
			assertEquals(s, validator.getCurrentState());
			


		} catch (InvalidTransitionException e) {
			fail("Should not throw here, just end in an invalid final state.");
		}

		try {
			assertFalse(validator.isValid("AB"));
		} catch (InvalidTransitionException e) {
			fail("Should not throw here, just end in an invalid final state.");
		}

		try {
			assertFalse(validator.isValid("ABC"));
		} catch (InvalidTransitionException e) {
			fail("Should not throw here, just end in an invalid final state.");
		}

		try {
			assertFalse(validator.isValid("ABCD"));
		} catch (InvalidTransitionException e) {
			fail("Should not throw here, just end in an invalid final state.");
		}

		try {
			validator.isValid("ABCDE");
			fail("Should have thrown an exception for >4 starting letters");
		} catch (InvalidTransitionException e) {
			assertEquals("Course name cannot start with more than 4 letters.", e.getMessage());
		}

		try {
			assertFalse(validator.isValid("A1"));
		} catch (InvalidTransitionException e) {
			fail("Should not throw; ends in an invalid final state D.");
		}

		try {
			assertFalse(validator.isValid("A12"));
		} catch (InvalidTransitionException e) {
			fail("Should not throw; ends in an invalid final state DD.");
		}

		try {
			assertTrue(validator.isValid("A123"));
		} catch (InvalidTransitionException e) {
			fail("Should be valid with 1 letter + 3 digits.");
		}

		try {
			assertTrue(validator.isValid("A123B"));
		} catch (InvalidTransitionException e) {
			fail("Should be valid with 1 letter + 3 digits + 1-letter suffix.");
		}

		try {
			validator.isValid("A1234");
			fail("Should have thrown an exception for a 4th digit.");
		} catch (InvalidTransitionException e) {
			assertEquals("Course name can only have 3 digits.", e.getMessage());
		}

		try {
			validator.isValid("A12B");
			fail("Should have thrown an exception for only 2 digits before letter.");
		} catch (InvalidTransitionException e) {
			assertEquals("Course name must have 3 digits.", e.getMessage());
		}

		try {
			validator.isValid("A123BC");
			fail("Should have thrown an exception for 2-letter suffix.");
		} catch (InvalidTransitionException e) {
			assertEquals("Course name can only have a 1 letter suffix.", e.getMessage());
		}

		try {
			validator.isValid("A123B1");
			fail("Should have thrown an exception for digit after suffix.");
		} catch (InvalidTransitionException e) {
			assertEquals("Course name cannot contain digits after the suffix.", e.getMessage());
		}

		try {
			validator.isValid("1ABC");
			fail("Should have thrown an exception for starting with digit.");
		} catch (InvalidTransitionException e) {
			assertEquals("Course name must start with a letter.", e.getMessage());
		}

		try {
			validator.isValid("A12!");
			fail("Should have thrown an exception for non-alphanumeric character.");
		} catch (InvalidTransitionException e) {
			assertEquals("Course name can only contain letters and digits.", e.getMessage());
		}
		
		try {
	        assertFalse(validator.isValid("AB1"));
	    } catch (InvalidTransitionException e) {
	        fail("Should not throw an exception for AB1");
	    }

	    try {
	        assertFalse(validator.isValid("ABC1"));
	    } catch (InvalidTransitionException e) {
	        fail("Should not throw an exception for ABC1");
	    }

	    try {
	        assertFalse(validator.isValid("ABCD1"));
	    } catch (InvalidTransitionException e) {
	        fail("Should not throw an exception for ABCD1");
	    }

	    try {
	        validator.isValid("AB1C");
	        fail("AB1C should throw an InvalidTransitionException (letter in stateD).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name must have 3 digits.", e.getMessage());
	    }

	    try {
	        assertTrue(validator.isValid("A123B"));
	    } catch (InvalidTransitionException e) {
	        fail("A123B should not throw an exception.");
	    }
	    
	    try {
	        validator.isValid("ABC101AA");
	        fail("ABC101AA should throw an InvalidTransitionException (letter in stateD).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name can only have a 1 letter suffix.", e.getMessage());
	    }
	    
	    try {
	        validator.isValid("ABC101A2");
	        fail("ABC101A2 should throw an InvalidTransitionException (letter in stateD).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name cannot contain digits after the suffix.", e.getMessage());
	    }
	    
	    try {
	        validator.isValid("!AB");
	        fail("!AB should throw an InvalidTransitionException (Other Character).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name can only contain letters and digits.", e.getMessage());
	    }
	    
	    try {
	        validator.isValid("A+");
	        fail("!AB should throw an InvalidTransitionException (Other Character).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name can only contain letters and digits.", e.getMessage());
	    }
	    
	    try {
	        validator.isValid("AB!");
	        fail("!AB should throw an InvalidTransitionException (Other Character).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name can only contain letters and digits.", e.getMessage());
	    }
	    
	    try {
	        validator.isValid("ABC10!");
	        fail("ABC10! should throw an InvalidTransitionException (Other Character).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name can only contain letters and digits.", e.getMessage());
	    }
	    
	    try {
	        validator.isValid("ABC101!");
	        fail("ABC101! should throw an InvalidTransitionException (Other Character).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name can only contain letters and digits.", e.getMessage());
	    }
	    
	    try {
	        validator.isValid("ABC101A!");
	        fail("ABC101A! should throw an InvalidTransitionException (Other Character).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name can only contain letters and digits.", e.getMessage());
	    }
	    
	    try {
	        validator.isValid("ABC101A!!");
	        fail("ABC101A!! should throw an InvalidTransitionException (Other Character).");
	    } catch (InvalidTransitionException e) {
	        assertEquals("Course name can only contain letters and digits.", e.getMessage());
	    }
	    
	}
}