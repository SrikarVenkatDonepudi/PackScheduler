/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.catalog;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;


import edu.ncsu.csc216.pack_scheduler.course.Course;



/**
 * This class tests the methods of the CourseCatalog class and its methods
 * @author Peter Holt
 */
class CourseCatalogTest {

	

	/** Valid course records */
	private final String validTestFile = "test-files/course_records.txt";
	
	/** Course name */
	private static final String NAME = "CSC216";
	/** Course title */
	private static final String TITLE = "Software Development Fundamentals";
	/** Course section */
	private static final String SECTION = "001";
	/** Course credits */
	private static final int CREDITS = 3;
	/** Course instructor id */
	private static final String INSTRUCTOR_ID = "sesmith5";
	/** Course enrollment capacity */
	private static final int ENROLLMENT_CAP = 10;
	/** Course meeting days */
	private static final String MEETING_DAYS = "TH";
	/** Course start time */
	private static final int START_TIME = 1330;
	/** Course end time */
	private static final int END_TIME = 1445;
	
	
	/**
	 * Tests removeCourseFromCatalog()
	 */
	@Test
	public void testRemoveCourseFromCatalog() {
		CourseCatalog cat = new CourseCatalog();
		cat.loadCoursesFromFile(validTestFile);
		
		//Get the catalog and make sure contents are correct
		//Name, section, title
		String [][] catalog = cat.getCourseCatalog();
		//Row 0
		assertEquals("CSC116", catalog[0][0]);
		assertEquals("001", catalog[0][1]);
		assertEquals("Intro to Programming - Java", catalog[0][2]);
		//Row 1
		assertEquals("CSC116", catalog[1][0]);
		assertEquals("002", catalog[1][1]);
		assertEquals("Intro to Programming - Java", catalog[1][2]);
		//Row 2
		assertEquals("CSC116", catalog[2][0]);
		assertEquals("003", catalog[2][1]);
		assertEquals("Intro to Programming - Java", catalog[2][2]);
		//Row 3
		assertEquals("CSC216", catalog[3][0]);
		assertEquals("001", catalog[3][1]);
		assertEquals("Software Development Fundamentals", catalog[3][2]);
		//Row 4
		assertEquals("CSC216", catalog[4][0]);
		assertEquals("002", catalog[4][1]);
		assertEquals("Software Development Fundamentals", catalog[4][2]);
		//Row 5
		assertEquals("CSC216", catalog[5][0]);
		assertEquals("601", catalog[5][1]);
		assertEquals("Software Development Fundamentals", catalog[5][2]);
		//Row 6
		assertEquals("CSC217", catalog[6][0]);
		assertEquals("202", catalog[6][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[6][2]);
		//Row 7
		assertEquals("CSC217", catalog[7][0]);
		assertEquals("211", catalog[7][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[7][2]);
		//Row 8
		assertEquals("CSC217", catalog[8][0]);
		assertEquals("223", catalog[8][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[8][2]);
		//Row 9
		assertEquals("CSC217", catalog[9][0]);
		assertEquals("601", catalog[9][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[9][2]);
		//Row 10
		assertEquals("CSC226", catalog[10][0]);
		assertEquals("001", catalog[10][1]);
		assertEquals("Discrete Mathematics for Computer Scientists", catalog[10][2]);
		//Row 11
		assertEquals("CSC230", catalog[11][0]);
		assertEquals("001", catalog[11][1]);
		assertEquals("C and Software Tools", catalog[11][2]);
		//Row 12
		assertEquals("CSC316", catalog[12][0]);
		assertEquals("001", catalog[12][1]);
		assertEquals("Data Structures and Algorithms", catalog[12][2]);
		
		cat.removeCourseFromCatalog(NAME, SECTION);
		
		String [][] catalog2 = cat.getCourseCatalog();
		//Row 0
		assertEquals("CSC116", catalog2[0][0]);
		assertEquals("001", catalog2[0][1]);
		assertEquals("Intro to Programming - Java", catalog2[0][2]);
		//Row 1
		assertEquals("CSC116", catalog2[1][0]);
		assertEquals("002", catalog2[1][1]);
		assertEquals("Intro to Programming - Java", catalog2[1][2]);
		//Row 2
		assertEquals("CSC116", catalog2[2][0]);
		assertEquals("003", catalog2[2][1]);
		assertEquals("Intro to Programming - Java", catalog2[2][2]);
		//Row 3
		assertEquals("CSC216", catalog2[3][0]);
		assertEquals("002", catalog2[3][1]);
		assertEquals("Software Development Fundamentals", catalog2[3][2]);
		//Row 4
		assertEquals("CSC216", catalog2[4][0]);
		assertEquals("601", catalog2[4][1]);
		assertEquals("Software Development Fundamentals", catalog2[4][2]);
		//Row 5
		assertEquals("CSC217", catalog2[5][0]);
		assertEquals("202", catalog2[5][1]);
		assertEquals("Software Development Fundamentals Lab", catalog2[5][2]);
		//Row 6
		assertEquals("CSC217", catalog2[6][0]);
		assertEquals("211", catalog2[6][1]);
		assertEquals("Software Development Fundamentals Lab", catalog2[6][2]);
		//Row 7
		assertEquals("CSC217", catalog2[7][0]);
		assertEquals("223", catalog2[7][1]);
		assertEquals("Software Development Fundamentals Lab", catalog2[7][2]);
		//Row 8
		assertEquals("CSC217", catalog2[8][0]);
		assertEquals("601", catalog2[8][1]);
		assertEquals("Software Development Fundamentals Lab", catalog2[8][2]);
		//Row 9
		assertEquals("CSC226", catalog2[9][0]);
		assertEquals("001", catalog2[9][1]);
		assertEquals("Discrete Mathematics for Computer Scientists", catalog2[9][2]);
		//Row 10
		assertEquals("CSC230", catalog2[10][0]);
		assertEquals("001", catalog2[10][1]);
		assertEquals("C and Software Tools", catalog2[10][2]);
		//Row 11
		assertEquals("CSC316", catalog2[11][0]);
		assertEquals("001", catalog2[11][1]);
		assertEquals("Data Structures and Algorithms", catalog2[11][2]);
		
		
	}
	
	/**
	 * Test CourseCatalog.getCourseFromCatalog().
	 */
	@Test
	public void testGetCourseFromCatalog() {
		CourseCatalog cat = new CourseCatalog();
		cat.loadCoursesFromFile(validTestFile);
		
		//Attempt to get a course that doesn't exist
		assertNull(cat.getCourseFromCatalog("CSC492", "001"));
		
		//Attempt to get a course that does exist
		Course c = new Course(NAME, TITLE, SECTION, CREDITS, INSTRUCTOR_ID, ENROLLMENT_CAP, MEETING_DAYS, START_TIME, END_TIME);
		c.setInstructorId(null);
		assertEquals(c, cat.getCourseFromCatalog("CSC216", "001"));
	}
	
	/**
	 * Tests getCourseCatalog()
	 */
	@Test
	public void testGetCourseCatalog() {
		CourseCatalog cat = new CourseCatalog();
		cat.loadCoursesFromFile(validTestFile);
		
		//Get the catalog and make sure contents are correct
		//Name, section, title
		String [][] catalog = cat.getCourseCatalog();
		//Row 0
		assertEquals("CSC116", catalog[0][0]);
		assertEquals("001", catalog[0][1]);
		assertEquals("Intro to Programming - Java", catalog[0][2]);
		//Row 1
		assertEquals("CSC116", catalog[1][0]);
		assertEquals("002", catalog[1][1]);
		assertEquals("Intro to Programming - Java", catalog[1][2]);
		//Row 2
		assertEquals("CSC116", catalog[2][0]);
		assertEquals("003", catalog[2][1]);
		assertEquals("Intro to Programming - Java", catalog[2][2]);
		//Row 3
		assertEquals("CSC216", catalog[3][0]);
		assertEquals("001", catalog[3][1]);
		assertEquals("Software Development Fundamentals", catalog[3][2]);
		//Row 4
		assertEquals("CSC216", catalog[4][0]);
		assertEquals("002", catalog[4][1]);
		assertEquals("Software Development Fundamentals", catalog[4][2]);
		//Row 5
		assertEquals("CSC216", catalog[5][0]);
		assertEquals("601", catalog[5][1]);
		assertEquals("Software Development Fundamentals", catalog[5][2]);
		//Row 6
		assertEquals("CSC217", catalog[6][0]);
		assertEquals("202", catalog[6][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[6][2]);
		//Row 7
		assertEquals("CSC217", catalog[7][0]);
		assertEquals("211", catalog[7][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[7][2]);
		//Row 8
		assertEquals("CSC217", catalog[8][0]);
		assertEquals("223", catalog[8][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[8][2]);
		//Row 9
		assertEquals("CSC217", catalog[9][0]);
		assertEquals("601", catalog[9][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[9][2]);
		//Row 10
		assertEquals("CSC226", catalog[10][0]);
		assertEquals("001", catalog[10][1]);
		assertEquals("Discrete Mathematics for Computer Scientists", catalog[10][2]);
		//Row 11
		assertEquals("CSC230", catalog[11][0]);
		assertEquals("001", catalog[11][1]);
		assertEquals("C and Software Tools", catalog[11][2]);
		//Row 12
		assertEquals("CSC316", catalog[12][0]);
		assertEquals("001", catalog[12][1]);
		assertEquals("Data Structures and Algorithms", catalog[12][2]);
	}
	
	
	/**
	 * Tests addCourseToCatalog()
	 */
	@Test
	public void addCourseToCatalog() {
		CourseCatalog cat = new CourseCatalog();
		cat.loadCoursesFromFile(validTestFile);
		
		//Get the catalog and make sure contents are correct
		//Name, section, title
		String [][] catalog = cat.getCourseCatalog();
		//Row 0
		assertEquals("CSC116", catalog[0][0]);
		assertEquals("001", catalog[0][1]);
		assertEquals("Intro to Programming - Java", catalog[0][2]);
		//Row 1
		assertEquals("CSC116", catalog[1][0]);
		assertEquals("002", catalog[1][1]);
		assertEquals("Intro to Programming - Java", catalog[1][2]);
		//Row 2
		assertEquals("CSC116", catalog[2][0]);
		assertEquals("003", catalog[2][1]);
		assertEquals("Intro to Programming - Java", catalog[2][2]);
		//Row 3
		assertEquals("CSC216", catalog[3][0]);
		assertEquals("001", catalog[3][1]);
		assertEquals("Software Development Fundamentals", catalog[3][2]);
		//Row 4
		assertEquals("CSC216", catalog[4][0]);
		assertEquals("002", catalog[4][1]);
		assertEquals("Software Development Fundamentals", catalog[4][2]);
		//Row 5
		assertEquals("CSC216", catalog[5][0]);
		assertEquals("601", catalog[5][1]);
		assertEquals("Software Development Fundamentals", catalog[5][2]);
		//Row 6
		assertEquals("CSC217", catalog[6][0]);
		assertEquals("202", catalog[6][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[6][2]);
		//Row 7
		assertEquals("CSC217", catalog[7][0]);
		assertEquals("211", catalog[7][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[7][2]);
		//Row 8
		assertEquals("CSC217", catalog[8][0]);
		assertEquals("223", catalog[8][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[8][2]);
		//Row 9
		assertEquals("CSC217", catalog[9][0]);
		assertEquals("601", catalog[9][1]);
		assertEquals("Software Development Fundamentals Lab", catalog[9][2]);
		//Row 10
		assertEquals("CSC226", catalog[10][0]);
		assertEquals("001", catalog[10][1]);
		assertEquals("Discrete Mathematics for Computer Scientists", catalog[10][2]);
		//Row 11
		assertEquals("CSC230", catalog[11][0]);
		assertEquals("001", catalog[11][1]);
		assertEquals("C and Software Tools", catalog[11][2]);
		//Row 12
		assertEquals("CSC316", catalog[12][0]);
		assertEquals("001", catalog[12][1]);
		assertEquals("Data Structures and Algorithms", catalog[12][2]);
		
		cat.removeCourseFromCatalog(NAME, SECTION);
		
		String [][] catalog2 = cat.getCourseCatalog();
		//Row 0
		assertEquals("CSC116", catalog2[0][0]);
		assertEquals("001", catalog2[0][1]);
		assertEquals("Intro to Programming - Java", catalog2[0][2]);
		//Row 1
		assertEquals("CSC116", catalog2[1][0]);
		assertEquals("002", catalog2[1][1]);
		assertEquals("Intro to Programming - Java", catalog2[1][2]);
		//Row 2
		assertEquals("CSC116", catalog2[2][0]);
		assertEquals("003", catalog2[2][1]);
		assertEquals("Intro to Programming - Java", catalog2[2][2]);
		//Row 3
		assertEquals("CSC216", catalog2[3][0]);
		assertEquals("002", catalog2[3][1]);
		assertEquals("Software Development Fundamentals", catalog2[3][2]);
		//Row 4
		assertEquals("CSC216", catalog2[4][0]);
		assertEquals("601", catalog2[4][1]);
		assertEquals("Software Development Fundamentals", catalog2[4][2]);
		//Row 5
		assertEquals("CSC217", catalog2[5][0]);
		assertEquals("202", catalog2[5][1]);
		assertEquals("Software Development Fundamentals Lab", catalog2[5][2]);
		//Row 6
		assertEquals("CSC217", catalog2[6][0]);
		assertEquals("211", catalog2[6][1]);
		assertEquals("Software Development Fundamentals Lab", catalog2[6][2]);
		//Row 7
		assertEquals("CSC217", catalog2[7][0]);
		assertEquals("223", catalog2[7][1]);
		assertEquals("Software Development Fundamentals Lab", catalog2[7][2]);
		//Row 8
		assertEquals("CSC217", catalog2[8][0]);
		assertEquals("601", catalog2[8][1]);
		assertEquals("Software Development Fundamentals Lab", catalog2[8][2]);
		//Row 9
		assertEquals("CSC226", catalog2[9][0]);
		assertEquals("001", catalog2[9][1]);
		assertEquals("Discrete Mathematics for Computer Scientists", catalog2[9][2]);
		//Row 10
		assertEquals("CSC230", catalog2[10][0]);
		assertEquals("001", catalog2[10][1]);
		assertEquals("C and Software Tools", catalog2[10][2]);
		//Row 11
		assertEquals("CSC316", catalog2[11][0]);
		assertEquals("001", catalog2[11][1]);
		assertEquals("Data Structures and Algorithms", catalog2[11][2]);
		
		
		cat.addCourseToCatalog(NAME, TITLE, SECTION, CREDITS, INSTRUCTOR_ID, ENROLLMENT_CAP, MEETING_DAYS, START_TIME, END_TIME);
		
		String [][] catalog3 = cat.getCourseCatalog();
		//Row 0
        assertEquals("CSC116", catalog3[0][0]);
        assertEquals("001", catalog3[0][1]);
        assertEquals("Intro to Programming - Java", catalog3[0][2]);
        //Row 1
        assertEquals("CSC116", catalog3[1][0]);
        assertEquals("002", catalog3[1][1]);
        assertEquals("Intro to Programming - Java", catalog3[1][2]);
        //Row 2
        assertEquals("CSC116", catalog3[2][0]);
        assertEquals("003", catalog3[2][1]);
        assertEquals("Intro to Programming - Java", catalog3[2][2]);
        //Row 3
        assertEquals("CSC216", catalog3[3][0]);
        assertEquals("001", catalog3[3][1]);
        assertEquals("Software Development Fundamentals", catalog3[3][2]);
        //Row 4
        assertEquals("CSC216", catalog3[4][0]);
        assertEquals("002", catalog3[4][1]);
        assertEquals("Software Development Fundamentals", catalog3[4][2]);
        //Row 5
        assertEquals("CSC216", catalog3[5][0]);
        assertEquals("601", catalog3[5][1]);
        assertEquals("Software Development Fundamentals", catalog3[5][2]);
        //Row 6
        assertEquals("CSC217", catalog3[6][0]);
        assertEquals("202", catalog3[6][1]);
        assertEquals("Software Development Fundamentals Lab", catalog3[6][2]);
        //Row 7
        assertEquals("CSC217", catalog3[7][0]);
        assertEquals("211", catalog3[7][1]);
        assertEquals("Software Development Fundamentals Lab", catalog3[7][2]);
        //Row 8
        assertEquals("CSC217", catalog3[8][0]);
        assertEquals("223", catalog3[8][1]);
        assertEquals("Software Development Fundamentals Lab", catalog3[8][2]);
        //Row 9
        assertEquals("CSC217", catalog3[9][0]);
        assertEquals("601", catalog3[9][1]);
        assertEquals("Software Development Fundamentals Lab", catalog3[9][2]);
        //Row 10
        assertEquals("CSC226", catalog3[10][0]);
        assertEquals("001", catalog3[10][1]);
        assertEquals("Discrete Mathematics for Computer Scientists", catalog3[10][2]);
        //Row 11
        assertEquals("CSC230", catalog3[11][0]);
        assertEquals("001", catalog3[11][1]);
        assertEquals("C and Software Tools", catalog3[11][2]);
        //Row 12
        assertEquals("CSC316", catalog3[12][0]);
        assertEquals("001", catalog3[12][1]);
        assertEquals("Data Structures and Algorithms", catalog3[12][2]);
				
	}

	
	
	/**
	 * Tests packScheduler SaveCourseCatolog()
	 */
	@Test
	public void saveCourseCatalog() {
		//Test that empty schedule exports correctly
		CourseCatalog cat = new CourseCatalog();
		cat.loadCoursesFromFile(validTestFile);
		cat.saveCourseCatalog("test-files/actual_valid_test_export.txt");
		checkFiles("test-files/expected_valid_test_export.txt", "test-files/actual_valid_test_export.txt");
		
		//Add courses and test that exports correctly
		cat.newCourseCatalog();
		cat.addCourseToCatalog(NAME, TITLE, SECTION, CREDITS, INSTRUCTOR_ID, ENROLLMENT_CAP, MEETING_DAYS, START_TIME, END_TIME);
		cat.addCourseToCatalog("MA305", TITLE, SECTION, CREDITS, INSTRUCTOR_ID, ENROLLMENT_CAP, MEETING_DAYS, START_TIME, END_TIME);
		
		assertEquals(2, cat.getCourseCatalog().length);
		cat.saveCourseCatalog("test-files/actual_catalog_export.txt");
		checkFiles("test-files/expected_catalog_export.txt", "test-files/actual_catalog_export.txt");
	}
	
	/**
	 * Helper method to compare two files for the same contents
	 * @param expFile expected output
	 * @param actFile actual output
	 */
	private void checkFiles(String expFile, String actFile) {
		try (Scanner expScanner = new Scanner(new File(expFile));
			 Scanner actScanner = new Scanner(new File(actFile));) {
			
			while (actScanner.hasNextLine()) {
				assertEquals(expScanner.nextLine(), actScanner.nextLine());
			}
			if (expScanner.hasNextLine()) {
				fail();
			}
			
			expScanner.close();
			actScanner.close();
		} catch (IOException e) {
			fail("Error reading files.");
		}
	}
	
}
