package edu.ncsu.csc216.pack_scheduler.course.validator;

/**
 * This class validates course names using a finite state machine (FSM) approach.
 * It ensures that course names follow a predefined format, containing only letters and digits.
 * @author Brynner Parks
 */
public class CourseNameValidator {

	/**
	 * Tracks whether the FSM is currently in a valid end state after processing the input.
	 */
	private boolean validEndState;

	/**
	 * The number of letters read so far in the course name prefix.
	 */
	private int letterCount;

	/**
	 * The number of digits read so far in the course name.
	 */
	private int digitCount;

	/**
	 * The current state of the finite state machine.
	 */
	private State currentState;

	/**
	 * The initial state of the FSM, before any characters have been processed.
	 */
	private final State stateInitial = new InitialState();

	/**
	 * The suffix state of the FSM, representing the optional letter suffix after three digits.
	 */
	private final State stateSuffix = new SuffixState();

	/**
	 * The letter state of the FSM, representing up to four letters at the start of the course name.
	 */
	private final State stateLetter = new LetterState();

	/**
	 * The digit state of the FSM, representing the digits that appear after the letters.
	 */
	private final State stateDigit = new DigitState();


	/**
	 * Constructs a CourseNameValidator.
	 */
	public CourseNameValidator() {
		this.letterCount = 0;
		this.digitCount = 0;
		this.validEndState = false;
		this.currentState = stateInitial;
	}

	/**
	 * Checks if the given course name is valid.
	 *
	 * @param course the name to check
	 * @return true if the name is valid, false otherwise
	 * @throws InvalidTransitionException if a transition that is not on the FSM is attempted
	 */
	public boolean isValid(String course) throws InvalidTransitionException {
		letterCount = 0;
		digitCount = 0;
		currentState = stateInitial;
		validEndState = false;

		for (int i = 0; i < course.length(); i++) {
			char c = course.charAt(i);
			if (!Character.isLetter(c) && !Character.isDigit(c)) {
				currentState.onOther();
			}
			if (Character.isLetter(c)) {
				currentState.onLetter();
			} else {
				currentState.onDigit();
			}
		}

		// The course name is valid only if we end in the DigitState (exactly 3 digits) or SuffixState (exactly 3 digits).
		validEndState = (currentState instanceof DigitState && digitCount == 3)
				|| (currentState instanceof SuffixState && digitCount == 3);
		return validEndState;
	}

	/**
	 * Gets the currentState
	 * @return the currentState
	 */
	public State getCurrentState() {
		return currentState;
	}

	
	/**
	 * Sets the currentState
	 * @param currentState the currentState to set
	 */
	public void setCurrentState(State currentState) {
		this.currentState = currentState;
	}

	/**
	 * Abstract class representing a state in the course name validation FSM.
	 * Has default implementation for when a character that is not a 
	 * letter or a digit is input.
	 */
	public abstract class State {

		/**
		 * Handles letter input in the FSM.
		 * @throws InvalidTransitionException if a letter is input when it should not be
		 */
		public abstract void onLetter() throws InvalidTransitionException;

		/**
		 * Handles digit input in the FSM.
		 * @throws InvalidTransitionException if a digit is input when it should not be
		 */
		public abstract void onDigit() throws InvalidTransitionException;

		/**
		 * Handles any invalid input in the FSM.
		 * @throws InvalidTransitionException if the input is not a letter or digit
		 */
		public void onOther() throws InvalidTransitionException {
			throw new InvalidTransitionException("Course name can only contain letters and digits.");
		}
	}

	/**
	 * Represents the initial state of the course name validation FSM.
	 * Only a letter should be allowed since a valid name starts with 1-4 letters
	 * @throws InvalidTransitionException if a digit is entered in the initial state
	 */
	private class InitialState extends State {

		/**
		 * Handles a letter input in the initial state.
		 */
		@Override
		public void onLetter() {
			setCurrentState(stateLetter);
			letterCount++;
		}

		/**
		 * Handles a digit input in the initial state.
		 * @throws InvalidTransitionException if the input is a digit in the initial state
		 */
		@Override
		public void onDigit() throws InvalidTransitionException {
			throw new InvalidTransitionException("Course name must start with a letter.");
		}
	}

	/**
	 * Represents the suffix state in the FSM, handling optional letter suffixes after numbers.
	 */
	private class SuffixState extends State {

		/**
		 * Handles a letter input in the suffix state.
		 * @throws InvalidTransitionException if the input is a letter in the suffix state
		 */
		public void onLetter() throws InvalidTransitionException {
			throw new InvalidTransitionException("Course name can only have a 1 letter suffix.");
		}

		/**
		 * Handles a digit input in the suffix state.
		 * @throws InvalidTransitionException if the input is a digit in the suffix state
		 */
		public void onDigit() throws InvalidTransitionException {
			throw new InvalidTransitionException("Course name cannot contain digits after the suffix.");
		}
	}

	/**
	 * Represents the digit state in the FSM, handling digits after letters.
	 */
	private class DigitState extends State {

		/**
		 * Handles a letter input in the digit state.
		 * @throws InvalidTransitionException if the input is a digit in the suffix state
		 */
		@Override
		public void onLetter() throws InvalidTransitionException {
			if (digitCount != 3) {
				throw new InvalidTransitionException("Course name must have 3 digits.");
			} else {
				setCurrentState(stateSuffix);
			}
		}

		/**
		 * Handles a digit input in the digit state.
		 * @throws InvalidTransitionException if there are already 3 or more digits
		 */
		@Override
		public void onDigit() throws InvalidTransitionException {
			if (digitCount < 3) {
				digitCount++;
			} else {
				throw new InvalidTransitionException("Course name can only have 3 digits.");
			}
		}
	}

	/**
	 * Represents the letter state in the FSM, handling letter inputs at the beginning of the course name.
	 */
	private class LetterState extends State {
		/** Maximum allowed letters for the prefix. */
		private static final int MAX_PREFIX_LETTERS = 4;

		/**
		 * Handles a letter input in the letter state.
		 * @throws InvalidTransitionException if there are any digits already or if there
		 * 									  are 4 or more letters already
		 */
		@Override
		public void onLetter() throws InvalidTransitionException {
			// If digits have already started, no more letters allowed.
			if (digitCount != 0) {
				throw new InvalidTransitionException("Course name cannot contain letters after digits.");
			}
			if (letterCount < MAX_PREFIX_LETTERS) {
				letterCount++;
			} else {
				throw new InvalidTransitionException("Course name cannot start with more than 4 letters.");
			}
			setCurrentState(this);
		}

		/**
		 * Handles a digit input in the letter state.
		 */
		@Override
		public void onDigit() {
			setCurrentState(stateDigit);
			digitCount++;
		}
	}
}