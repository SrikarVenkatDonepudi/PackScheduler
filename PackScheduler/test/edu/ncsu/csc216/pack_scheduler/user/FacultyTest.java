package edu.ncsu.csc216.pack_scheduler.user;

import static org.junit.jupiter.api.Assertions.*;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import org.junit.jupiter.api.Test;

/**
 * Test Cases for Faculty class.
 * 
 * @author Srikar Donepudi(Svdonepu)
 */
class FacultyTest {
	
	/** Test Student's first name. */
	private String firstName = "first";
	/** Test Student's last name */
	private String lastName = "last";
	/** Test Student's id */
	private String id = "flast";
	/** Test Student's email */
	private String email = "first_last@ncsu.edu";
	/** Test Student's hashed password */
	private String hashPW;
	/** Test Student's Max Courses*/
	private int maxCourses = 3;

	/** Hashing algorithm */
	private static final String HASH_ALGORITHM = "SHA-256";

	//This is a block of code that is executed when the StudentTest object is
		//created by JUnit.  Since we only need to generate the hashed version
		//of the plaintext password once, we want to create it as the StudentTest object is
		//constructed.  By automating the hash of the plaintext password, we are
		//not tied to a specific hash implementation.  We can change the algorithm
		//easily.
		{
			try {
				String plaintextPW = "password";
				MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
				digest.update(plaintextPW.getBytes());
				this.hashPW = Base64.getEncoder().encodeToString(digest.digest());
			} catch (NoSuchAlgorithmException e) {
				fail("An unexpected NoSuchAlgorithmException was thrown.");
			}
		}
		
		/**
		 * Test toString() method.
		 */
		@Test
		public void testToString() {
			Faculty s1 = new Faculty(firstName, lastName, id, email, hashPW);
			assertEquals("first,last,flast,first_last@ncsu.edu," + hashPW + ",3", s1.toString());
		}
		
		
		/**
		 * Test functionality of the name methods.
		 */
		@Test
		public void testName() {
		    // test valid getters and setters
		    User s1 = new Faculty(firstName, lastName, id, email, hashPW);
		    String testFirst = "first1", testLast = "last1";
		    s1.setFirstName(testFirst);
		    s1.setLastName(testLast);
		    assertEquals(testFirst, s1.getFirstName());
		    assertEquals(testLast, s1.getLastName());
		    
		    // test invalid setters
		    Exception e1 = assertThrows(IllegalArgumentException.class, () -> s1.setFirstName(""));
		    assertEquals(e1.getMessage(), "Invalid first name");
		    
		    Exception e2 = assertThrows(IllegalArgumentException.class, () -> s1.setLastName(null));
	        assertEquals(e2.getMessage(), "Invalid last name");
		    
		}
		
		
		/**
		 * Test id methods
		 */
		@Test
		public void testId() {
		    // test getter
		    Faculty s1 = new Faculty(firstName, lastName, id, email, hashPW);
	        assertEquals(id, s1.getId());
	        
	        // test invalid setter
	        Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Faculty(firstName, lastName, null, email, hashPW));
	        assertEquals(e1.getMessage(), "Invalid id");
	        
		}
		
		
		/**
	     * Test email methods
	     */
	    @Test
	    public void testEmail() {
	        // test valid getter and setter
	        User s1 = new Faculty(firstName, lastName, id, email, hashPW);
	        String testEmail = "First_last1@@ncsu.edu";
	        s1.setEmail(testEmail);
	        assertEquals(testEmail, s1.getEmail());
	        
	        // test invalid setter
	        Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Faculty(firstName, lastName, id, null, hashPW));
	        assertEquals(e1.getMessage(), "Invalid email");
	        
	        Exception e2 = assertThrows(IllegalArgumentException.class, () -> new Faculty(firstName, lastName, id, "no", hashPW));
	        assertEquals(e2.getMessage(), "Invalid email");
	        
	        Exception e3 = assertThrows(IllegalArgumentException.class, () -> new Faculty(firstName, lastName, id, "First_Last@ncsuude", hashPW));
	        assertEquals(e3.getMessage(), "Invalid email");
	        
	        Exception e4 = assertThrows(IllegalArgumentException.class, () -> new Faculty(firstName, lastName, id, "First.Last@ncsuude", hashPW));
	        assertEquals(e4.getMessage(), "Invalid email");
	        
	    }
	    
	    /**
	     * Test password methods
	     */
	    @Test
	    public void testPassword() {
	        // test getter
	        User s1 = new Faculty(firstName, lastName, id, email, hashPW);
	        String stringPassword = "Password";
	        s1.setPassword(stringPassword);
	        assertEquals(stringPassword, s1.getPassword());
	        
	        
	        // test invalid setter
	        Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Faculty(firstName, lastName, id, email, null));
	        assertEquals(e1.getMessage(), "Invalid password");
	        
	    }
	    
	    
	    /**
	     * Test max credits methods
	     */
	    @Test
	    public void testMaxCoursess() {
	        // test getter
	        Faculty s1 = new Faculty(firstName, lastName, id, email, hashPW, maxCourses);
	        assertEquals(maxCourses, s1.getMaxCourses());
	        
	        
	        // test invalid setter
	        Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Faculty(firstName, lastName, id, email, hashPW, 0));
	        assertEquals(e1.getMessage(), "Invalid max courses");
	        
	        Exception e2 = assertThrows(IllegalArgumentException.class, () -> new Faculty(firstName, lastName, id, email, hashPW, 20));
	        assertEquals(e2.getMessage(), "Invalid max courses");
	        
	        s1 = new Faculty(firstName, lastName, id, email, hashPW, 2);
	        assertEquals(2, s1.getMaxCourses());
	    }
	    
	    
	    /**
	     * test hash code method
	     */
	    @Test
	    public void testHashCode() {
	        Faculty s1 = new Faculty(firstName, lastName, id, email, hashPW, maxCourses);
	        Faculty s2 = new Faculty(firstName, lastName, id, email, hashPW, maxCourses);
	        Faculty s3 = new Faculty("no", lastName, id, email, hashPW, maxCourses);
	        
	        assertEquals(s1.hashCode(), s2.hashCode());
	        assertNotEquals(s1.hashCode(), s3.hashCode());
	        
	    }
		
	    /**
	     * Test equals methods
	     */
	    @Test
	    public void testequals() {

	        Faculty s1 = new Faculty(firstName, lastName, id, email, hashPW, maxCourses);
	        assertEquals(s1, s1);
	        assertEquals(s1, new Faculty(firstName, lastName, id, email, hashPW, maxCourses));
	        assertNotEquals(s1, null);
	        assertNotEquals(s1, "no");
	        assertNotEquals(s1, new Faculty("no", lastName, id, email, hashPW, maxCourses));
	        assertNotEquals(s1, new Faculty(firstName, "no", id, email, hashPW, maxCourses));
	        assertNotEquals(s1, new Faculty(firstName, lastName, "no", email, hashPW, maxCourses));
	        assertNotEquals(s1, new Faculty(firstName, lastName, id, "no@ncsu.edu", hashPW, maxCourses));
	        assertNotEquals(s1, new Faculty(firstName, lastName, id, email, "no", maxCourses));
	    }

}