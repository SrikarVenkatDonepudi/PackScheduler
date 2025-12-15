package edu.ncsu.csc216.pack_scheduler.user;

/**
 * This class is the abstract parent class for both Student and Registrar class
 * 
 * @author Peter Holt
 */
public abstract class User {

	/** The first name of the user*/
	private String firstName;
	/** The last name of the user*/
	private String lastName;
	/** The id for the user*/
	private String id;
	/** The user's email*/
	private String email;
	/** the password for the user's account*/
	private String password;

	
	/**
	 * This Constructs the users basic fields for first name last name, id, email, and password;
	 * @param firstName is the first name of the student
	 * @param lastName is the last name of the student
	 * @param id is the id of the student's account
	 * @param email is the email for the student
	 * @param hashPW is the password for the student's account
	 * @throws IllegalArgumentException if any of the setter methods called find that a parameter is invalid
	 */
	public User(String firstName, String lastName, String id, String email, String hashPW) {
		setFirstName(firstName);
		setLastName(lastName);
		setId(id);
		setEmail(email);
		setPassword(hashPW);
		
	}

	/**
	 * Returns the firstName  field of the user
	 * @return firstName, the first name of the user
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * Checks the parameter first name to make sure it is valid and if valid assigned the 
	 * field first name to the value of the first name provided.
	 * @param firstName the first name of the user to be assigned to the local field
	 * @throws IllegalArgumentException is the parameter for first name is either null or empty
	 */
	public void setFirstName(String firstName) {
		if (nullOrEmpty(firstName)) {
			throw new IllegalArgumentException("Invalid first name");
		}
		else {
		this.firstName = firstName;
		}
	}

	/**
	 * This method returns the value of the field lastName for the User object
	 * @return lastName, the last name of the user
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * This method checks if the parameter lastName is valid and if valid the parameter
	 * value is then assigned to the field lastName for the User object
	 * @param lastName is the last name of the user that will be assigned to the field lastName
	 * @throws IllegalArgumentException if the parameter value to be assigned to the field lastName is either an empty string or null.
	 */
	public void setLastName(String lastName) {
		if (nullOrEmpty(lastName)) {
			throw new IllegalArgumentException("Invalid last name");
		}
		else {
		this.lastName =  lastName;
		}
	}

	/**
	 * This method returns the value of the id field of the User object
	 * @return id field of the User object
	 */
	public String getId() {
		return id;
	}

	/**
	 * This method checks whether the parameter value of id is either null or empty and if not the value of
	 * the parameter is assigned to the value of the User object field id
	 * @param id is the value that is to be assigned to the User object field id 
	 * if the parameter is neither null or an empty string
	 * @throws IllegalArgumentException if the value of the parameter is either null or an empty string
	 */
	protected void setId(String id) {
		if (nullOrEmpty(id)) {
			throw new IllegalArgumentException("Invalid id");
		}
		else {
		this.id =  id;
		}
	}

	/**
	 * This method returns the value of the email field of the User object
	 * @return email, the users email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * This method checks whether the format of the suggested value for the email field of the User object
	 * is valid and if valid it assigns this value to the User object field email
	 * @param email to set the local field email to if the parameter's value is of valid format
	 * @throws IllegalArgumentException if the format of the passed parameter value is not valid. The value is not valid if
	 *  the parameter is null or and empty string, the parameter contains no '@' symbol or contains no "." or if 
	 *  the last "." comes before the first '@' in the email address.
	 */
	public void setEmail(String email) {
		if(nullOrEmpty(email)) {
			throw new IllegalArgumentException("Invalid email");
		}
		
		boolean containsAt = false;
		int indexOfAt = 0;
		boolean containsPeriod = false;
		int indexOfPeriod = 0;
	
		for ( int i = 0; i < email.length(); i++) {
			if('@' == email.charAt(i) && !containsAt) {
				containsAt = true;
				indexOfAt = i;
			}
			else if('.' == email.charAt(i)) {
				containsPeriod = true;
				indexOfPeriod = i;
			}
		}
		if(!containsAt || !containsPeriod || indexOfAt > indexOfPeriod) {
			throw new IllegalArgumentException("Invalid email");
		}
		else {
			this.email = email;
		}
	}
	
	/**
	 * This helper method is used in the if statements of setter methods it is for checking whether
	 * a string is either null or an empty string if the string is either null or an empty string, 
	 * the method will return true.
	 * @param string is the String that will be checked to see if it is either null or an empty string
	 * @return true if the string parameter is either null or an empty string
	 */
	boolean nullOrEmpty(String string) {
		return string == null || "".equals(string);
	}

	/**
	 * This method returns the value of the password field of the User object
	 * @return password, the users password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * This method checks if the value of the password parameter is valid, if valid the password field of
	 * the user object is assigned the value of the parameter. the parameter password is valid so long as it is 
	 * not null or and empty string.
	 * @param password the password to assign to the User field password if it is valid
	 * @throws IllegalArgumentException if the proposed password passed is either null or and empty string.
	 */
	public void setPassword(String password) {
		if (nullOrEmpty(password)) {
			throw new IllegalArgumentException("Invalid password");
		}
		else {
			this.password = password;
		}
	}
	
	/**
	 * Generates a new hashCode for User Object
	 * @return result the completed has code for the User object
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + email.hashCode();
		result = prime * result + firstName.hashCode();
		result = prime * result + id.hashCode();
		result = prime * result + lastName.hashCode();
		result = prime * result + password.hashCode();
		return result;
	}
	
	/**
	 * Compares all fields of each object to check if the other object of the User class is equal
	 * across all fields.
	 * @param obj is the object that will have its fields compared to that of the local User object to see if both objects
	 * are equal
	 * @return true if the User objects are equal meaning every field is identical.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		
		User other = (User) obj;
		
	
		return firstName.equals(other.firstName) &&
		           lastName.equals(other.lastName) &&
		           id.equals(other.id) &&
		           email.equals(other.email) &&
		           password.equals(other.password);	
	}
	
	 /**
	 * This method returns the fields of the User object in a comma delimited format of
	 * firstName,lastName,id,email,hashedPassword,maxCredits
	 * @return string that is the fields of the User object in a comma delimited format of
	 * firstName,lastName,id,email,hashedPassword,maxCredits
	 */
	@Override
	public String toString() {
		String string = firstName + "," + lastName  + "," + id + "," + email + "," + password;
		return string;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}