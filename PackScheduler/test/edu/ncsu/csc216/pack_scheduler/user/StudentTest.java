package edu.ncsu.csc216.pack_scheduler.user;


import static org.junit.jupiter.api.Assertions.*;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.pack_scheduler.course.Course;

/**
 * Tests the Student object.
 * @author SarahHeckman
 * @author Ian Patrick
 * @author Peter Holt
 * @author Swara Belur
 */
public class StudentTest {
	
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
	/** Test Student's Max Credits*/
	private int maxCredits = 4;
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
		Student s1 = new Student(firstName, lastName, id, email, hashPW);
		assertEquals("first,last,flast,first_last@ncsu.edu," + hashPW + ",18", s1.toString());
	}
	
	/**
	 * Test functionality of the name methods.
	 */
	@Test
	public void testName() {
	    // test valid getters and setters
	    User s1 = new Student(firstName, lastName, id, email, hashPW);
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
	    Student s1 = new Student(firstName, lastName, id, email, hashPW);
        assertEquals(id, s1.getId());
        
        // test invalid setter
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, null, email, hashPW));
        assertEquals(e1.getMessage(), "Invalid id");
        
	}
	
	/**
     * Test email methods
     */
    @Test
    public void testEmail() {
        // test valid getter and setter
        User s1 = new Student(firstName, lastName, id, email, hashPW);
        String testEmail = "First_last1@@ncsu.edu";
        s1.setEmail(testEmail);
        assertEquals(testEmail, s1.getEmail());
        
        // test invalid setter
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, null, hashPW));
        assertEquals(e1.getMessage(), "Invalid email");
        
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, "no", hashPW));
        assertEquals(e2.getMessage(), "Invalid email");
        
        Exception e3 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, "First_Last@ncsuude", hashPW));
        assertEquals(e3.getMessage(), "Invalid email");
        
        Exception e4 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, "First.Last@ncsuude", hashPW));
        assertEquals(e4.getMessage(), "Invalid email");
        
    }
    
    /**
     * Test password methods
     */
    @Test
    public void testPassword() {
        // test getter
        User s1 = new Student(firstName, lastName, id, email, hashPW);
        String stringPassword = "Password";
        s1.setPassword(stringPassword);
        assertEquals(stringPassword, s1.getPassword());
        
        
        // test invalid setter
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, email, null));
        assertEquals(e1.getMessage(), "Invalid password");
        
    }
    
    /**
     * Test max credits methods
     */
    @Test
    public void testMaxCredits() {
        // test getter
        Student s1 = new Student(firstName, lastName, id, email, hashPW, maxCredits);
        assertEquals(maxCredits, s1.getMaxCredits());
        
        
        // test invalid setter
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, email, hashPW, 0));
        assertEquals(e1.getMessage(), "Invalid max credits");
        
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> new Student(firstName, lastName, id, email, hashPW, 20));
        assertEquals(e2.getMessage(), "Invalid max credits");
    }
    
    /**
     * test hash code method
     */
    @Test
    public void testHashCode() {
        Student s1 = new Student(firstName, lastName, id, email, hashPW, maxCredits);
        Student s2 = new Student(firstName, lastName, id, email, hashPW, maxCredits);
        Student s3 = new Student("no", lastName, id, email, hashPW, maxCredits);
        
        assertEquals(s1.hashCode(), s2.hashCode());
        assertNotEquals(s1.hashCode(), s3.hashCode());
        
    }
    
    /**
     * Test equals methods
     */
    @Test
    public void testequals() {

        Student s1 = new Student(firstName, lastName, id, email, hashPW, maxCredits);
        assertEquals(s1, s1);
        assertEquals(s1, new Student(firstName, lastName, id, email, hashPW, maxCredits));
        assertNotEquals(s1, null);
        assertNotEquals(s1, "no");
        assertNotEquals(s1, new Student("no", lastName, id, email, hashPW, maxCredits));
        assertNotEquals(s1, new Student(firstName, "no", id, email, hashPW, maxCredits));
        assertNotEquals(s1, new Student(firstName, lastName, "no", email, hashPW, maxCredits));
        assertNotEquals(s1, new Student(firstName, lastName, id, "no@ncsu.edu", hashPW, maxCredits));
        assertNotEquals(s1, new Student(firstName, lastName, id, email, "no", maxCredits));
        assertNotEquals(s1, new Student(firstName, lastName, id, email, hashPW, 5));
        
        
    }
    
    /**
     * Testing compareTo method in Student
     */
    @Test
    public void testCompareTo() {
    	Student s1 = new Student("a", "a", "a", "sbelur@ncsu.edu", "hello", 15);
    	Student s2 = new Student("a", "b", "pholt3", "pholt3@ncsu.edu", "hello", 16);
    	Student s3 = new Student("b", "a", "sponge2", "sponge2@ncsu.edu", "hello", 18);
    	Student s4 = new Student("a", "a", "b", "impatric@ncsu.edu", "hello", 17);
    	Student s5 = new Student("a", "a", "a", "sbelur@ncsu.edu", "hello", 15);
    	
    	
    	//Checks that compareTo returns 0 if equal
		assertEquals(0, s1.compareTo(s1));
		assertEquals(0, s2.compareTo(s2));
		assertEquals(0, s3.compareTo(s3));
		assertEquals(0, s4.compareTo(s4));
		
		//Checks that compareTo returns 1 if less than specified object
		assertEquals(1, s2.compareTo(s1));
		assertEquals(1, s3.compareTo(s1));
		assertEquals(1, s4.compareTo(s1));
		
		//Checks that compareTo returns -1 if greater than specified object
		assertEquals(-1, s1.compareTo(s2));
		assertEquals(-1, s1.compareTo(s3));
		assertEquals(-1, s1.compareTo(s4));
		
		//Checks that reversing the order reverses the sign
		assertEquals(-s2.compareTo(s1), s1.compareTo(s2));
		assertEquals(-s3.compareTo(s1), s1.compareTo(s3));
		assertEquals(-s4.compareTo(s1), s1.compareTo(s4));
		
		//Checks that compareTo honors transitive property
		assertEquals(1, s4.compareTo(s1));
		assertEquals(1, s3.compareTo(s4));
		assertEquals(1, s3.compareTo(s1));
		
		
		
		//Checks if  x.compareTo(y)==0 implies that x.compareTo(z)) == (y.compareTo(z)), for all z.
		assertEquals(0, s1.compareTo(s5));
		assertEquals(1, s2.compareTo(s1));
		assertEquals(1, s2.compareTo(s5));
		assertEquals(-1, s1.compareTo(s3));
		assertEquals(-1, s5.compareTo(s3));
		
		// Check alternative flows
		assertThrows(NullPointerException.class, () -> s1.compareTo(null));
		
		//compare To only checks lastName, firstName, unityId for alphabetical order so
		//two equally ranked student objects will not necessarily be equal
    }
    
    /**
     * Test the canAdd method
     */
    @Test
    public void testCanAdd() {
        Student s1 = new Student("a", "a", "a", "sbelur@ncsu.edu", "hello", 3);
        Course c1 = new Course("CSC216", "Software Development Fundamentals", "001", 5, "sesmith5", 15, "MW", 1300, 1450);
        Course c2 = new Course("CSC216", "Software Development Fundamentals", "001", 2, "sesmith5", 15, "MW", 1300, 1450);
        assertTrue(s1.canAdd(c2));
        assertFalse(s1.canAdd(c1));
        assertEquals(0, s1.getSchedule().getScheduleCredits());
    }

}
