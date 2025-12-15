package edu.ncsu.csc216.pack_scheduler.user.schedule;



import edu.ncsu.csc216.pack_scheduler.course.Course;
import edu.ncsu.csc216.pack_scheduler.util.ArrayList;

/**
 * Schedules the Courses for Students
 */
public class Schedule {

	/** The full schedule of Courses */
	private ArrayList<Course> schedule;

	/** The title of the Schedule */
	private String title;

	/**
	 * The constructor for the Schedule class
	 */
	public Schedule() {
		schedule = new ArrayList<Course>();
		title = "My Schedule";
	}

	/**
	 * Adds a course to schedule
	 * @param course Course to be added to the schedule
	 * @return true if the Course was successfully added 
	 * @throws IllegalArgumentException if the course cannot be added
	 */
	public boolean addCourseToSchedule(Course course) {
		for (int i = 0; i < schedule.size(); i++) {
			Course currentCourse = schedule.get(i);
			if (course.getName().equals(currentCourse.getName())) {
				throw new IllegalArgumentException("You are already enrolled in " + course.getName());
		
			}
			try {
				course.checkConflict(currentCourse);
			} catch(Exception ConflictException) {
				throw new IllegalArgumentException("The course cannot be added due to a conflict.");
			}
		}

		schedule.add(course);
		return true;
	}

	/**
	 * Removes a course from the schedule
	 * @param course Course to be removed from the Schedule
	 * @return true if the Course was successfully removed
	 */
	public boolean removeCourseFromSchedule(Course course) {
		int index = -1;
		Course courseRemoved = null;
		for (int i = 0; i < schedule.size(); i++) {
			if (schedule.get(i).isDuplicate(course)) {
				index = i;
			}
			if (index > -1) {
				courseRemoved = schedule.remove(index);
			}
			if (courseRemoved != null) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Resets the schedule clearing all of the Activities
	 */
	public void resetSchedule() {
		schedule = new ArrayList<Course>();
		title = "My Schedule";
	}

	/**
	 * Gets a 2D String array containing all the Courses on the Schedule
	 * @return a 2D String array containing all the Courses in the Schedule
	 */
	public String[][] getScheduledCourses() {
		String[][] scheduledCourses = new String[schedule.size()][5];
		String[] shortArray = new String[5];
		for (int i = 0; i < schedule.size(); i++) {
			Course currentCourse = schedule.get(i);
			shortArray = currentCourse.getShortDisplayArray();
			scheduledCourses[i][0] = shortArray[0];
			scheduledCourses[i][1] = shortArray[1];
			scheduledCourses[i][2] = shortArray[2];
			scheduledCourses[i][3] = shortArray[3];
			scheduledCourses[i][4] = shortArray[4];
		}
		return scheduledCourses;
	}

	/**
	 * Sets the title of the schedule
	 * @param title the title wanted for this Schedule
	 * @throws IllegalArgumentException if the title parameter is null
	 */
	public void setTitle(String title) {
		if (title == null) {
			throw new IllegalArgumentException("Title cannot be null.");
		}
		this.title = title;
	}

	/**
	 * Gets the title of the Schedule
	 * @return the title of the Schedule
	 */
	public String getTitle() {
		return title;
	}
	
	
	/**
	 * This method calculates a cumulative sum of credits and
	 *  returns the sum of total credits in the Schedule
	 * @return the sum of total credits in the Schedule
	 */
	public int getScheduleCredits() {
		int sum = 0;
		for(int i = 0; i < schedule.size(); i++) {
			sum = sum + schedule.get(i).getCredits();
		}
		return sum;
	}
	
	 
	/**
	 * This method returns true if the Course can be added to the schedule. 
	 * If the Course is null, if the Course is already in the schedule,
	 * or if there is a conflict, canAdd() will return false.
	 * @param course the course that will be checked to see if if can be added.
	 * @return true if the course can be added, false if the Course is null, or
	 *  already in the schedule, or there is a conflict.
	 */
	public boolean canAdd(Course course) {
		if(course == null) {
			return false;
		}
		for (int i = 0; i < schedule.size(); i++) {
			Course currentCourse = schedule.get(i);
			if (course.getName().equals(currentCourse.getName())) {
				return false;
		
			}
			try {
				course.checkConflict(currentCourse);
			} catch(Exception ConflictException) {
				return false;
			}
		}
		
		
		
		return true;
	}
}
