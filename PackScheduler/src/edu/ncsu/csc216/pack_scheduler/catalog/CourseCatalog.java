/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.catalog;



import java.io.FileNotFoundException;
import java.io.IOException;

import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.io.CourseRecordIO;
import edu.ncsu.csc217.collections.list.SortedList;


/**
 * This class manages a catalog of Courses with based on the SortedList  of Courses called "catalog"
 * Courses can be added from files or via parameters as well as removed, and the catalog can be 
 * saved to a file.
 * @author Peter Holt
 */
public class CourseCatalog {

	/** This ArrayList stores List of all available Courses */
	private SortedList<Course> catalog;
	
	/**
	 * This method constructs an empty Course catalog
	 */
	public CourseCatalog() {
		
		catalog = new SortedList<Course>();
		
	
	}
		
	/**
	 * This method constructs a new Course catalog
	 */
	public void newCourseCatalog() {
		
		catalog = new SortedList<Course>();
		
	
	}
	
	/**
	 * This method calls on CourseRecordIO to create a SortedList of the Courses
	 * contained in a file with the given file name and assign those values to catalog
	 * @param fileName the name of the file that the Courses will be constructed from
	 * @throws IllegalArgumentException if the file cannot be found
	 */
	public void loadCoursesFromFile(String fileName) {
		
		try {
			catalog = CourseRecordIO.readCourseRecords(fileName);
			
		} catch(FileNotFoundException e) {
			throw new IllegalArgumentException("Unable to read file " + fileName);
		} 
	}
	

	/**
	 * This method calls the constructor of Course to construct a course object from the parameters
	 * and then check that this Course is not a duplicate of another Course in the catalog before
	 * adding the newly constructed course to the catalog
	 * @param name          name of Course
	 * @param title         title of Course
	 * @param section       section of Course
	 * @param credits       credit hours for Course
	 * @param instructorId  instructor's unity id
	 * @param enrollmentCap the max amount of Students that can be enrolled
	 * @param meetingDays   meeting days for Course as series of chars
	 * @param startTime     start time for Course
	 * @param endTime       end time for Course
	 * @return added, the boolean indicating whether the Course was added to the catalog
	 * @throws IllegalArgumentException passed from Course Constructor if the parameters given are not appropriate and
	 * interfere with construction
	 */
	public boolean addCourseToCatalog(String name, String title, String section, int credits, String instructorId, int enrollmentCap, String meetingDays,
				int startTime, int endTime) {
		boolean added = false;
		Course newCourse = new Course(name, title, section, credits, instructorId, enrollmentCap, meetingDays, startTime, endTime);
		
		if(newCourse != null) {
			for (int i = 0; i < catalog.size(); i++) {
				if (newCourse.isDuplicate(catalog.get(i))) {
					return added;
				}
			}
		}
		
		catalog.add(newCourse);
		added = true;
		return added;
		
	}
	
	
	/**
	 * This method removes a Course object from the catalog by matching the name and section
	 * @param name of the Course to be removed
	 * @param section the section of the Course to be removed
	 * @return true if the Course was able to be removed from the catalog, false if the course was not found
	 * and could not be removed.
	 */
	public boolean removeCourseFromCatalog(String name, String section) {
	
		for(int i = 0; i < catalog.size(); i++) {
			if(catalog.get(i).getName().equals(name) && catalog.get(i).getSection().equals(section)) {
				catalog.remove(i);
				return true;
				
			}
		}
		return false;
	}
	
	
	/**
	 * This method searches the catalog for a Course with the provided name and section and returns
	 * it if found, if not it returns null.
	 * @param name the name of the course being searched for
	 * @param section the section of the course being searched for
	 * @return the Course with the corresponding name and section if found, if not return null
	 */
	public Course getCourseFromCatalog(String name, String section) {
		for(int i = 0; i < catalog.size(); i++) {
			if(name.equals(catalog.get(i).getName()) && section.equals(catalog.get(i).getSection())){
				return catalog.get(i);
			}
		}
		return null;
	}
	
	/**
	 * This method converts catalog of courses into 2D String array of short form Strings of
	 * each Course's field values
	 * @return the course catalog in 2D String array format with one short form string array (name, section, title, meetignString)
	 * of field values for each course.
	 */
	public String[][] getCourseCatalog() {
		
		String[][] catalogString = new String[catalog.size()][4];
		if (catalog.size() == 0) {
			return catalogString;
		}
		for (int i = 0; i < catalog.size(); i++) {
			Course c = catalog.get(i);
			catalogString[i] = c.getShortDisplayArray();
			
		}
		return catalogString;
	}
	
	/**
	 * This method writes the contents of the catalog to a file with the provided file name
	 * @param fileName the name of the file that the catalog Courses will be written to
	 * @throws IllegalArgumentException if the file cannot be saved
	 */
	public void saveCourseCatalog(String fileName) {
		
		try {
			CourseRecordIO.writeCourseRecords(fileName, catalog);
		} catch (IOException e){
			throw new IllegalArgumentException("The file cannot be saved.");
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
