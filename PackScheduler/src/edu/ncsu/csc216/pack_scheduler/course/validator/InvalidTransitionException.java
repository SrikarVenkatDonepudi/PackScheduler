package edu.ncsu.csc216.pack_scheduler.course.validator;

/**
 * Checked Exception class to create a conflict when an invalid transition is
 * attempted within the finite state machine\
 * @author Ian Patrick
 */
public class InvalidTransitionException extends Exception {
    
    /** ID used for serialization */
    private static final long serialVersionUID = 1L;
    
    /**
     * Exception constructor with a message parameter
     * @param message the message to send with the exception
     */
    public InvalidTransitionException(String message) {
        super(message);    
    }
    
    /**
     * Parameterless constructor that uses the default exception message
     */
    public InvalidTransitionException() {
        this("Invalid FSM Transition.");
    }
    
    
}
