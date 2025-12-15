package edu.ncsu.csc216.pack_scheduler.directory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import org.junit.Before;
import org.junit.jupiter.api.Test;

/**
 * Test class for the FacultyDirectory class
 * @author Colby
 */
public class FacultyDirectoryTest {
	
	/** Valid course records */
	private final String validTestFile = "test-files/faculty_records.txt";
	/** Invalid course records */
	private final String invalidTestFile = "test-files/invalid_faculty_records.txt";
	/** Test first name */
	private static final String FIRST_NAME = "Fac";
	/** Test last name */
	private static final String LAST_NAME = "Ulty";
	/** Test id */
	private static final String ID = "fulty";
	/** Test email */
	private static final String EMAIL = "fulty@ncsu.edu";
	/** Test password */
	private static final String PASSWORD = "pw";
	/** Test max credits */
	private static final int MAX_COURSES = 3;
	
	/**
	 * Resets course_records.txt for use in other tests.
	 * @throws Exception if something fails during setup.
	 */
	@Before
	public void setUp() throws Exception {		
		//Reset faculty_records.txt so that it's fine for other needed tests
		Path sourcePath = FileSystems.getDefault().getPath("test-files", "expected_full_faculty_records.txt");
		Path destinationPath = FileSystems.getDefault().getPath("test-files", "faculty_records.txt");
		try {
			Files.deleteIfExists(destinationPath);
			Files.copy(sourcePath, destinationPath);
		} catch (IOException e) {
			fail("Unable to reset files");
		}
	}

	/**
	 * Tests FacultyDirectory().
	 */
	@Test
	public void testFacultyDirectory() {
		//Test that the FacultyDirectory is initialized to an empty list
		FacultyDirectory sd = new FacultyDirectory();
		assertFalse(sd.removeFaculty("sesmith5"));
		assertEquals(0, sd.getFacultyDirectory().length);
	}

	/**
	 * Tests FacultyDirectory.testNewFacultyDirectory().
	 */
	@Test
	public void testNewFacultyDirectory() {
		//Test that if there are faculty in the directory, they 
		//are removed after calling newFacultyDirectory().
		FacultyDirectory sd = new FacultyDirectory();
		
		sd.loadFacultyFromFile(validTestFile);
		assertEquals(8, sd.getFacultyDirectory().length);
		
		sd.newFacultyDirectory();
		assertEquals(0, sd.getFacultyDirectory().length);
	}

	/**
	 * Tests FacultyDirectory.loadFacultyFromFile().
	 */
	@Test
	public void testLoadFacultysFromFile() {
		FacultyDirectory sd = new FacultyDirectory();
				
		//Test valid file
		sd.loadFacultyFromFile(validTestFile);
		assertEquals(8, sd.getFacultyDirectory().length);
		
		// test invalid file
		sd.loadFacultyFromFile(invalidTestFile);
        assertEquals(0, sd.getFacultyDirectory().length);
        
        // test invalid file name
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> sd.loadFacultyFromFile("/invalid/path/to/file.txt")); 
        assertEquals(e1.getMessage(), "Unable to read file /invalid/path/to/file.txt");
	}
	
	/**
	 * Tests FacultyDirectory.getFacultyById().
	 */
	@Test
	public void testgetFacultyById() {
		FacultyDirectory sd = new FacultyDirectory();
				
		//Test valid file
		sd.loadFacultyFromFile(validTestFile);
		assertEquals(8, sd.getFacultyDirectory().length);
		
		
		assertEquals("Ashely,Witt,awitt,mollis@Fuscealiquetmagna.net,MMlS+rEiw/l1nwKm2Vw3WLJGtP7iOZV7LU/uRuJhcMQ=,2",
					sd.getFacultyById("awitt").toString());
		
		assertEquals("Norman,Brady,nbrady,pede.nonummy@elitfermentum.co.uk,MMlS+rEiw/l1nwKm2Vw3WLJGtP7iOZV7LU/uRuJhcMQ=,1",
				sd.getFacultyById("nbrady").toString());

	}

	/**
	 * Tests FacultyDirectory.addFaculty().
	 */
	@Test
	public void testAddFaculty() {
		FacultyDirectory sd = new FacultyDirectory();
		
		//Test valid Faculty
		sd.addFaculty(FIRST_NAME, LAST_NAME, ID, EMAIL, PASSWORD, PASSWORD, MAX_COURSES);
		String [][] facultyDirectory = sd.getFacultyDirectory();
		assertEquals(1, facultyDirectory.length);
		assertEquals(FIRST_NAME, facultyDirectory[0][0]);
		assertEquals(LAST_NAME, facultyDirectory[0][1]);
		assertEquals(ID, facultyDirectory[0][2]);
		
		// invalid password
		Exception e1 = assertThrows(IllegalArgumentException.class, () -> sd.addFaculty(LAST_NAME, FIRST_NAME, ID, EMAIL, null, PASSWORD, MAX_COURSES)); 
		Exception e2 = assertThrows(IllegalArgumentException.class, () -> sd.addFaculty(LAST_NAME, FIRST_NAME, ID, EMAIL, PASSWORD, null, MAX_COURSES)); 
		Exception e3 = assertThrows(IllegalArgumentException.class, () -> sd.addFaculty(LAST_NAME, FIRST_NAME, ID, EMAIL, "", PASSWORD, MAX_COURSES)); 
		Exception e4 = assertThrows(IllegalArgumentException.class, () -> sd.addFaculty(LAST_NAME, FIRST_NAME, ID, EMAIL, PASSWORD, "", MAX_COURSES)); 
		assertEquals(e1.getMessage(), "Invalid password");
		assertEquals(e2.getMessage(), "Invalid password");
		assertEquals(e3.getMessage(), "Invalid password");
		assertEquals(e4.getMessage(), "Invalid password");
		
		// password mismatch
		Exception e5 = assertThrows(IllegalArgumentException.class, () -> sd.addFaculty(LAST_NAME, FIRST_NAME, ID, EMAIL, PASSWORD, PASSWORD + "1", MAX_COURSES));
		assertEquals(e5.getMessage(), "Passwords do not match");
		
		// invalid max credits
		assertThrows(IllegalArgumentException.class, () -> sd.addFaculty(LAST_NAME, FIRST_NAME, ID + "1", EMAIL, PASSWORD, PASSWORD, 0));
		assertThrows(IllegalArgumentException.class, () -> sd.addFaculty(LAST_NAME, FIRST_NAME, ID + "2", EMAIL, PASSWORD, PASSWORD, 20));
		
		// repeat faculty
		assertFalse(sd.addFaculty(LAST_NAME, FIRST_NAME, ID, EMAIL, PASSWORD, PASSWORD, MAX_COURSES));
	}

	/**
	 * Tests FacultyDirectory.removeFaculty().
	 */
	@Test
	public void testRemoveFaculty() {
		FacultyDirectory sd = new FacultyDirectory();
				
		//Add faculty and remove
		sd.loadFacultyFromFile(validTestFile);
		assertEquals(8, sd.getFacultyDirectory().length);
		assertTrue(sd.removeFaculty("nbrady"));
		String [][] facultyDirectory = sd.getFacultyDirectory();
		assertEquals(7, facultyDirectory.length);
		assertEquals("Kevyn", facultyDirectory[4][0]);
		assertEquals("Patel", facultyDirectory[4][1]);
		assertEquals("kpatel", facultyDirectory[4][2]);
	}

	/**
	 * Tests FacultyDirectory.saveFacultyDirectory().
	 */
	@Test
	public void testSaveFacultyDirectory() {
		FacultyDirectory sd = new FacultyDirectory();
		
		//Add a faculty
		sd.addFaculty("Ashely", "Witt", "awitt", "mollis@Fuscealiquetmagna.net", "pw", "pw", 2);
		assertEquals(1, sd.getFacultyDirectory().length);
		//Add a faculty
		sd.addFaculty("Fiona", "Meadows", "fmeadow", "pharetra.sed@et.org", "pw", "pw", 3);
		assertEquals(2, sd.getFacultyDirectory().length);
		//Add a faculty
		sd.addFaculty("Brent", "Brewer", "bbrewer", "sem.semper@orcisem.co.uk", "pw", "pw", 1);
		assertEquals(3, sd.getFacultyDirectory().length);
		// valid test name
		sd.saveFacultyDirectory("test-files/actual_faculty_records.txt");
		checkFiles("test-files/expected_faculty_records.txt", "test-files/actual_faculty_records.txt");
		// invalid test name
		Exception e1 =  assertThrows(IllegalArgumentException.class, () -> sd.saveFacultyDirectory("/invalid/path/to/file.txt"));
		assertEquals(e1.getMessage(), "Unable to write to file /invalid/path/to/file.txt");
	}
	
	/**
	 * Helper method to compare two files for the same contents
	 * @param expFile expected output
	 * @param actFile actual output
	 */
	private void checkFiles(String expFile, String actFile) {
		try {
			Scanner expScanner = new Scanner(new FileInputStream(expFile));
			Scanner actScanner = new Scanner(new FileInputStream(actFile));
			
			while (expScanner.hasNextLine()) {
				assertEquals(expScanner.nextLine(), actScanner.nextLine());
			}
			
			expScanner.close();
			actScanner.close();
		} catch (IOException e) {
			fail("Error reading files.");
		}
	}

}
