package edu.ncsu.csc216.pack_scheduler.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.pack_scheduler.directory.StudentDirectory;


/**
 * Tests functionality of studentRecordIO class.
 * @author Swara Belur
 * @author Ian Patrick
 * @author Peter Holt
 */
public class StudentRecordIOTest {
    /** Valid course records */
    private final String validTestFile = "test-files/student_records.txt";
    /** Invalid course records */
    private final String invalidTestFile = "test-files/invalid_student_records.txt";
    
    
    /**
     * Tests StudentDirectory.loadStudentsFromFile().
     */
    @Test
    public void testLoadStudentsFromFile() {
        StudentDirectory sd = new StudentDirectory();
        
        // RecordIO does not have a user constructor, but the default constructor should still function.
        StudentRecordIO sr =  new StudentRecordIO();
        assertTrue(sr instanceof Object);
                
        // Test valid file
        sd.loadStudentsFromFile(validTestFile);
        assertEquals(10, sd.getStudentDirectory().length);
        
        // test invalid file
        sd.loadStudentsFromFile(invalidTestFile);
        assertEquals(0, sd.getStudentDirectory().length);
        
        // test invalid file name
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> sd.loadStudentsFromFile("/invalid/path/to/file.txt")); 
        assertEquals(e1.getMessage(), "Unable to read file /invalid/path/to/file.txt");
    }
    
    /**
     * Tests StudentDirectory.saveStudentDirectory().
     */
    @Test
    public void testSaveStudentDirectory() {
        StudentDirectory sd = new StudentDirectory();
        
        //Add a student
        sd.addStudent("Zahir", "King", "zking", "orci.Donec@ametmassaQuisque.com", "pw", "pw", 15);
        assertEquals(1, sd.getStudentDirectory().length);
        // valid test name
        sd.saveStudentDirectory("test-files/actual_student_records.txt");
        checkFiles("test-files/expected_student_records.txt", "test-files/actual_student_records.txt");
        // invalid test name
        Exception e1 =  assertThrows(IllegalArgumentException.class, () -> sd.saveStudentDirectory("/invalid/path/to/file.txt"));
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
