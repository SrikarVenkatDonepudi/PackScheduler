/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course;

/**
 * This interface specifies a method for checking if an Activity has a start and end time that is in conflict with
 * the start and end time of another Activity already on the Schedule
 * 
 * @author Peter Holt
 */
public interface Conflict {
	

	/**
	 * This method throws a ConflictException if the start and end times of the given
	 * Activity overlap with the start and end times of a Activity already in the 
	 * Schedule.
	 * @param possibleConflictActivity is the Activity that will have its start and end times
	 * compared to those currently on the Schedule to make sure that they do not conflict.
	 * @throws ConflictException if the start and end times of the parameter activity overlap with
	 * the start and end times of another Activity already in the Schedule.
	 */
	void checkConflict(Activity possibleConflictActivity) throws ConflictException;
}
