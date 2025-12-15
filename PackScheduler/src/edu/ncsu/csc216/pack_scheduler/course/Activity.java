package edu.ncsu.csc216.pack_scheduler.course;

/**
 * This class serves as a super class for the Course class, it has fields for title, meeting days, start time,
 * and end time of activities. It includes abstract methods for 
 * generating 2D string arrays of child class fields and concrete getters and setters for shared subclass fields.
 * 
 * @author Peter Holt
 */
public abstract class Activity implements Conflict {

	/** Activity's title. */
	private String title;
	/** Activity's meeting days */
	private String meetingDays;
	/** Activity's starting time */
	private int startTime;
	/** Activity's ending time */
	private int endTime;
	/**
	 * The upper limit for the number of hours that should be represented in a
	 * military time format
	 */
	private static final int UPPER_HOUR = 24;
	/**
	 * The upper limit for the number of minutes that should be represented in a
	 * given time
	 */
	private static final int UPPER_MINUTE = 60;
	/**
	 * The upper limit for the number of hours that should be represented in a
	 * standard time format
	 */
	private static final int STANDARD_UPPER_HOUR = 12;

	/**
	 * Constructs an object of the Activity class by calling object super class constructor
	 * the setTitle() method and the setMeetingDaysAndTimes() method
	 * @param title the title of the activity
	 * @param meetingDays the days this activity is scheduled to meet
	 * @param startTime the time the activity is scheduled to begin
	 * @param endTime the time the activity is scheduled to end
	 * @throws IllegalArgumentException from the setter methods that are called
	 * if any of the parameters have an invalid value or format.
	 */
    public Activity(String title, String meetingDays, int startTime, int endTime) {
        super();
        setTitle(title);
        setMeetingDaysAndTime(meetingDays, startTime, endTime);
    }


	/**
	 * Returns the title of the Activity
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Sets the title of the Activity so long as suggested title is not null or empty
	 * @param title the title to set
	 * @throws IllegalArgumentException if title parameter is a null or empty string
	 */
	public void setTitle(String title) {
	
		// Conditional 2:
		if (title == null || title.length() == 0) {
			throw new IllegalArgumentException("Invalid title.");
		}
	
		this.title = title;
	}

	/**
	 * Returns the days on which the Activity meets
	 * @return the meetingDays
	 */
	public String getMeetingDays() {
		return meetingDays;
	}

	/**
	 * Sets the days and times at which the Activity meets, starts and ends
	 * with error checking to make sure the times are in bounds for military
	 * time values.
	 * @param meetingDays the meetingDays to set
	 * @param startTime is the start time to set for the Activity
	 * @param endTime is the endTime to set for the Activity
	 * @throws IllegalArgumentException if the startTime or endTime is not between
	 * 0000 and 2359.
	 */
	public void setMeetingDaysAndTime(String meetingDays, int startTime, int endTime) {
		
	
		// break apart startTime and endTime into hours and minutes
	
		int startHour = getHours(startTime);
		int startMin = getMins(startTime);
		int endHour = getHours(endTime);
		int endMin = getMins(endTime);
	
		if (startHour < 0 || !(startHour < UPPER_HOUR)) { // not between 0 and 23, inclusive
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
	
		if (startMin < 0 || !(startMin < UPPER_MINUTE)) { // not between 0 and 59, inclusive
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
	
		if (endHour < 0 || !(endHour < UPPER_HOUR)) {// not between 0 and 23, inclusive
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
	
		if (endMin < 0 || !(endMin < UPPER_MINUTE)) { // not between 0 and 59, inclusive
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
	
		// everything is valid and works together!
		// set fields for meetingDays, startTime, and endTime
	
		this.meetingDays = meetingDays;
		this.startTime = startTime;
		this.endTime = endTime;
	}

	/**
	 * This helper method extracts the hour component from a time in military time format
	 * @param time is the military time format of time entered
	 * @return the hour component from a military time format
	 */
	private int getHours(int time) {
		int hours = time / 100;
		return hours;
	}

	/**
	 * This helper method extracts the minutes component from a time in military time
	 * format
	 * @param time is the military time format of time entered
	 * @return the minute component from a military time format
	 */
	private int getMins(int time) {
		int mins = time % 100;
		return mins;
	}

	/**
	 * Returns the start time of the Activity
	 * @return the startTime
	 */
	public int getStartTime() {
		return startTime;
	}

	/**
	 * Returns the end time of the Activity
	 * @return the endTime
	 */
	public int getEndTime() {
		return endTime;
	}

	/**
	 * This method returns the meeting string in the format "DD 00:00AM-00:00PM" or the String 
	 * "Arranged" if the meetingDays value is "A".
	 * @return string of the meeting time in format "DD 00:00AM-00:00PM", but if meetingDays
	 * value is "A".
	 */
	public String getMeetingString() {
	
		String standardStartTime = getTimeString(startTime);
		String standardEndTime = getTimeString(endTime);
	
		String meetingString;
	
		if ("A".equals(meetingDays)) {
			meetingString = "Arranged";
		} else {
			meetingString = meetingDays + " " + standardStartTime + "-" + standardEndTime;
	
		}
	
		return meetingString;
	
	}

	/**
	 * This method converts military format times to standard time format
	 * @param time is the time input in military time format that will converted to
	 * standard format
	 * @return standardTime is the military time given in standard time format
	 */
	private String getTimeString(int time) {
	
		int hours = getHours(time);
		int mins = getMins(time);
		String minsString = ":";
	
		String hourSuffix = "AM";
	
		if (hours > STANDARD_UPPER_HOUR) {
			hours = hours - STANDARD_UPPER_HOUR;
			hourSuffix = "PM";
		} else if (hours == STANDARD_UPPER_HOUR) {
			hourSuffix = "PM";
		} else if (hours == 0) {
			hours = STANDARD_UPPER_HOUR;
			hourSuffix = "AM";
		}
	
		int minsStringAdjustment = 10;
		if (mins < minsStringAdjustment) {
			minsString = minsString + "0" + mins;
		} else {
			minsString = minsString + mins;
		}
	
		String standardTime = hours + minsString + hourSuffix;
	
		return standardTime;
	}
	
	/**
	 * Creates the string of length 4 to populate the rows of the course catalog and student schedule
	 * @return String Array which is the string Array of the Activity fields of length 4 (name, section, title, meetignString)
	 * used to populate the rows of the course catalog and student schedule
	 */
	public abstract String[] getShortDisplayArray(); 
	
	/**
	 * Creates the string of length 7 used to display Activity field values / details
	 * in the final schedule 
	 * @return String Array is the string array of length 7 (name, section, title, credits, instructorId, meetingString)
	 * used to display Activity fields in the final schedule
	 */
	public abstract String[] getLongDisplayArray();
	
	/**
	 * This method is for checking whether two Activities are duplicates so that if a Course
	 * of the same name as one that is already in the schedule
	 * will be flagged as a duplicate
	 * @param activity is the Activity to compare to the local Activity
	 * @return true if the parameter Activity is a duplicate of the local Activity
	 */
	public abstract boolean isDuplicate(Activity activity);
	
	/**
     * This method Checks for timing conflicts among the times of Activity's
     * already in the Schedule and the parameter activity while ignoring Arranged Courses
     * @param possibleConflictActivity is the activity that will have it's
     * times checked against the times of Activities already in the schedule
     * to see if the times conflict.
     * @throws ConflictException if the times of the parameter Activity conflict with 
     * another activity already in the schedule even by containing the same minute on
     * the same day of the week.
     */
	@Override
	public void checkConflict(Activity possibleConflictActivity) throws ConflictException {
		String meetingDaysPossible = possibleConflictActivity.getMeetingDays();
		
		for(int i = 0; i < meetingDays.length(); i++) {
			for(int j = 0; j < possibleConflictActivity.getMeetingDays().length(); j++) {
				if(meetingDays.charAt(i) == meetingDaysPossible.charAt(j) && meetingDays.charAt(i) != 'A' && meetingDaysPossible.charAt(j) != 'A' &&
						(possibleConflictActivity.getEndTime() <= endTime && possibleConflictActivity.getEndTime() >= startTime || 
								possibleConflictActivity.getStartTime() <= endTime && possibleConflictActivity.getEndTime() >= startTime)) {
						throw new ConflictException();
						
					
				}
			}
		}
		
		
	}
	
	
	/**
	 * This method creates the hashcode for Activity objects based on the the values
	 * in the object's fields.
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + endTime;
		result = prime * result + ((meetingDays == null) ? 0 : meetingDays.hashCode());
		result = prime * result + startTime;
		result = prime * result + ((title == null) ? 0 : title.hashCode());
		return result;
	}

	
	/**
	 * This method compares two Activity Objects to see if they are equal by comparing the fields
	 * fields by field for equality
	 * @param obj is the Activity object being compared to the local one
	 * @return returns true if the Activity Objects are equal, false if they are not
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Activity other = (Activity) obj;
		if (endTime != other.endTime)
			return false;
		if (meetingDays == null) {
			if (other.meetingDays != null)
				return false;
		} else if (!meetingDays.equals(other.meetingDays))
			return false;
		if (startTime != other.startTime)
			return false;
		if (title == null) {
			if (other.title != null)
				return false;
		} else if (!title.equals(other.title))
			return false;
		return true;

	}

}