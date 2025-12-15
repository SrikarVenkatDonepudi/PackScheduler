/**
 * 
 */
package edu.ncsu.csc216.pack_scheduler.course;

/**
 * This Class extends Exception to create an Exception specific to conflicts in the times
 * of an Activity with another Activity arising from overlap in their start and/or end times .
 * 
 * @author Peter Holt
 */
public class ConflictException extends Exception {
	
	/**ID used for serialization*/
	private static final long serialVersionUID = 1L;
	
	/**
	 * This method throws a ConflictException with the provided message parameter contents
	 * @param exceptionMessage is the message describing the specifics of the error
	 */
	public ConflictException(String exceptionMessage) {
		super(exceptionMessage);
	}
	
	/**
	 * This method calls the other ConflictException method with a generic
	 * exception message to provide with the ConflictException.
	 */
	public ConflictException() {
		this("Schedule conflict.");
	}

}
