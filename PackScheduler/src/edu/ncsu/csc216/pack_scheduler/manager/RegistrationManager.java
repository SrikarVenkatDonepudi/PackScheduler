package edu.ncsu.csc216.pack_scheduler.manager;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Properties;

import edu.ncsu.csc216.pack_scheduler.catalog.CourseCatalog;
import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.course.roll.CourseRoll;
import edu.ncsu.csc216.pack_scheduler.directory.FacultyDirectory;
import edu.ncsu.csc216.pack_scheduler.directory.StudentDirectory;
import edu.ncsu.csc216.pack_scheduler.user.Faculty;
import edu.ncsu.csc216.pack_scheduler.user.Student;
import edu.ncsu.csc216.pack_scheduler.user.User;
import edu.ncsu.csc216.pack_scheduler.user.schedule.Schedule;

/**
 * This class managers the creation of Registration Manager singleton and manages a course catalog, faculty directory and student directory
 * @author Peter Holt
 * @author Colby Chamlbin
 */
public class RegistrationManager {
	
	/** the singleton Instance of the RegistrationManager */
	private static RegistrationManager instance;
	/** The Catalog of Courses */
	private CourseCatalog courseCatalog;
	/** the Directory of all Students*/
	private StudentDirectory studentDirectory;
	/** the Directory of all Faculty */
	private FacultyDirectory facultyDirectory;
	/** The registrar user */
	private User registrar;
	/** The User either Registrar or Student currently masking changes*/
	private User currentUser;
	/** Hashing algorithm */
	private static final String HASH_ALGORITHM = "SHA-256";
	/** The properties file for the registrar */
	private static final String PROP_FILE = "registrar.properties";

	/** 
	 * Calls the registrar constructor to create a new registrar and 
	 * instantiate the CourseCatalog and the Student Directory
	 *  
	*/
	private RegistrationManager() {
		createRegistrar();
		courseCatalog = new CourseCatalog();
	    studentDirectory = new StudentDirectory();
	    facultyDirectory = new FacultyDirectory();
	}
	
	/** 
	 * Creates as new registrar from the properties files
	 * @throws IllegalArgumentException if the registrar cannot be created with the
	 * message "Cannot create registrar."
	 */
	private void createRegistrar() {
		Properties prop = new Properties();
		
		try (InputStream input = new FileInputStream(PROP_FILE)) {
			prop.load(input);
			
			String hashPW = hashPW(prop.getProperty("pw"));
			
			registrar = new Registrar(prop.getProperty("first"), prop.getProperty("last"), prop.getProperty("id"), prop.getProperty("email"), hashPW);
		} catch (IOException e) {
			throw new IllegalArgumentException("Cannot create registrar.");
		}
	}
	
	/**
	 * This method creates a hashed Password using the password and a hash algorithm
	 * @param pw the password to make the hash password from
	 * @return  the new hashed Password
	 * @throws IllegalArgumentException if password cannot be hashed
	 */
	private String hashPW(String pw) {
		try {
			MessageDigest digest1 = MessageDigest.getInstance(HASH_ALGORITHM);
			digest1.update(pw.getBytes());
			return Base64.getEncoder().encodeToString(digest1.digest());
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalArgumentException("Cannot hash password");
		}
	}
	
	/**
	 * Instantiates the singleton instance of RegistrationManager
	 * @return the singleton instance of RegistrationManager
	 */
	public static synchronized RegistrationManager getInstance() {
		  if (instance == null) {
			instance = new RegistrationManager();
		}
		return instance;
	}
	
	/**
	 * Returns the Course catalog
	 * @return Returns the Course catalog
	 */
	public CourseCatalog getCourseCatalog() {
		return courseCatalog;
	}
	
	/**
	 * Returns the studentDirectory
	 * @return Returns the studentDirectory
	 */
	public StudentDirectory getStudentDirectory() {
		return studentDirectory;
	}
	
	/**
	 * Returns the facultyDirectory
	 * @return Returns the facultyDirectory
	 */
	public FacultyDirectory getFacultyDirectory() {
		return facultyDirectory;
	}

	/**
	 * Logs student in by retrieving the student by their Id and then checking 
	 * that they have the correct password
	 * @return true if login id and password is correct otherwise false
	 * @param id the id of the user to login
	 * @param password the password of the user to login
	 * @throws IllegalArgumentException if the user does not exist
	 */
	public boolean login(String id, String password) {
	    if(currentUser != null) {
	    	return false;
	    }
		
		Student s = studentDirectory.getStudentById(id);
		Faculty f = facultyDirectory.getFacultyById(id);
	    
//	    if (s != null || f != null) { // Ensure s and f are not null before calling getPassword()
//	        String localHashPW = hashPW(password);
//	        if (s.getPassword().equals(localHashPW)) {
//	            currentUser = s;
//	            return true;
//	        } else if (f.getPassword().equals(localHashPW)) {
//	        	currentUser = f;
//	        	return true;
//	        }
//	    } else if (s == null && f == null && !registrar.getId().equals(id)) {
//	    	throw new IllegalArgumentException("User doesn't exist.");
//	    }
	    
		String localHashPW = hashPW(password);
	    if (s != null) {
	    	if (s.getPassword().equals(localHashPW)) {
	            currentUser = s;
	            return true;
	    	}
	    } else if (f != null) {
	    	if (f.getPassword().equals(localHashPW)) {
	        	currentUser = f;
	        	return true;
	        }
	    } else {
	    	if (s == null && f == null && !registrar.getId().equals(id)) {
		    	throw new IllegalArgumentException("User doesn't exist.");
	    	}
	    }

	    if (registrar.getId().equals(id) && registrar.getPassword().equals(localHashPW)) {
	        currentUser = registrar;
	        return true;
	    }

	    return false;
	}

	/** 
	 * Changes currentUser null
	 */
	public void logout() {
		currentUser = null; 
	}
	
	/**
	 * Returns the current user
	 * @return the currentUser
	 */
	public User getCurrentUser() {
		
		return currentUser;
	}
	
	/**
	 * This method Clears both the courseCatalog and the studentDirectory
	 * By setting them both to null and instantiating a new one of each
	 */
	public void clearData() {
		if(courseCatalog == null) {
			courseCatalog = new CourseCatalog();
		}
		else {
			courseCatalog.newCourseCatalog();
		}
		if(studentDirectory == null) {
			studentDirectory = new StudentDirectory();
		} else {
			studentDirectory.newStudentDirectory();
		}
		if(facultyDirectory == null) {
			facultyDirectory = new FacultyDirectory();
		} else {
			facultyDirectory.newFacultyDirectory();
		}
		
		
	}
	
	/**
	 * This is the private inner class Registrar that extends user
	 */
	private static class Registrar extends User {
		/**
		 * This method creates a Registrar's user through a call to the User superClass
		 * @param firstName the Registrar's first name
		 * @param lastName the Registrar's last name
		 * @param id the Registrar's id
		 * @param email the Registrar's email
		 * @param hashPW the Registrar's hash password
		 * @throws IllegalArgumentException if any of the setter methods called in superclass
		 *  find that a parameter is invalid
		 */
		public Registrar(String firstName, String lastName, String id, String email, String hashPW) {
			super(firstName, lastName, id, email, hashPW);
		}
	}
	
	/**
	 * Returns true if the logged in student can enroll in the given course.
	 * @param c Course to enroll in
	 * @return true if enrolled
	 */
	public boolean enrollStudentInCourse(Course c) {
	    if (!(currentUser instanceof Student)) {
	        throw new IllegalArgumentException("Illegal Action");
	    }
	    try {
	        Student s = (Student)currentUser;
	        Schedule schedule = s.getSchedule();
	        CourseRoll roll = c.getCourseRoll();
	        
	        if (s.canAdd(c) && roll.canEnroll(s)) {
	            schedule.addCourseToSchedule(c);
	            roll.enroll(s);
	            return true;
	        }
	        
	    } catch (IllegalArgumentException e) {
	        return false;
	    }
	    return false;
	}

	/**
	 * Returns true if the logged in student can drop the given course.
	 * @param c Course to drop
	 * @return true if dropped
	 */
	public boolean dropStudentFromCourse(Course c) {
	    if (!(currentUser instanceof Student)) {
	        throw new IllegalArgumentException("Illegal Action");
	    }
	    try {
	        Student s = (Student)currentUser;
	        c.getCourseRoll().drop(s);
	        return s.getSchedule().removeCourseFromSchedule(c);
	    } catch (IllegalArgumentException e) {
	        return false; 
	    }
	}

	/**
	 * Resets the logged in student's schedule by dropping them
	 * from every course and then resetting the schedule.
	 */
	public void resetSchedule() {
	    if (!(currentUser instanceof Student)) {
	        throw new IllegalArgumentException("Illegal Action");
	    }
	    try {
	        Student s = (Student)currentUser;
	        Schedule schedule = s.getSchedule();
	        String [][] scheduleArray = schedule.getScheduledCourses();
	        for (int i = 0; i < scheduleArray.length; i++) {
	            Course c = courseCatalog.getCourseFromCatalog(scheduleArray[i][0], scheduleArray[i][1]);
	            c.getCourseRoll().drop(s);
	        }
	        schedule.resetSchedule();
	    } catch (IllegalArgumentException e) {
	        //do nothing 
	    }
	}
	
	/**
	 * Adds a Course to a Faculty's schedule
	 * @param course the course to add to the schedule
	 * @param faculty the faculty to add the course to
	 * @return true if the operation was successful, false otherwise
	 */
	public boolean addFacultyToCourse(Course course, Faculty faculty) {
		if (currentUser != registrar) {
	        throw new IllegalArgumentException("Illegal Action");
	    }
		
        if (!faculty.isOverloaded()) {
        	faculty.getSchedule().addCourseToSchedule(course);
            return true;
        }
        
	    return false;
	}
	
	/**
	 * Removes a Course to a Faculty's schedule
	 * @param course the course to remove from the schedule
	 * @param faculty the faculty to remove from the course
	 * @return true if the operation was successful, false otherwise
	 */
	public boolean removeFacultyFromCourse(Course course, Faculty faculty) {
		if (currentUser != registrar) {
	        throw new IllegalArgumentException("Illegal Action");
	    }
	    return faculty.getSchedule().removeCourseFromSchedule(course);
	}
	
	/**
	 * resets the faculty's schedule so there are no courses.
	 * @param faculty the faculty object whose schedule to reset
	 */
	public void resetFacultySchedule(Faculty faculty) {
		if (currentUser == null || currentUser != registrar) {
			throw new IllegalArgumentException("Illegal Action");
		} else {
			faculty.getSchedule().resetSchedule();
		}
	}
	
	
}