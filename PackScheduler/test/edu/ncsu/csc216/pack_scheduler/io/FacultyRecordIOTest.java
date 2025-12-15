package edu.ncsu.csc216.pack_scheduler.io;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.pack_scheduler.directory.FacultyDirectory;

/**
 * Test class for the FacultyRecordIOTest
 * @author Colby
 */
public class FacultyRecordIOTest {
	
	/** Valid course records */
    private final String validTestFile = "test-files/faculty_records.txt";
    /** Invalid course records */
    private final String invalidTestFile = "test-files/invalid_faculty_records.txt";
    
    
    /**
     * Tests FacultyDirectory.loadFacultysFromFile().
     */
    @Test
    public void testLoadFacultyFromFile() {
        FacultyDirectory sd = new FacultyDirectory();
        
        // RecordIO does not have a user constructor, but the default constructor should still function.
        FacultyRecordIO sr =  new FacultyRecordIO();
        assertTrue(sr instanceof Object);
                
        // Test valid file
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
