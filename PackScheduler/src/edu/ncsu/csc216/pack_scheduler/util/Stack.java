package edu.ncsu.csc216.pack_scheduler.util;

/**
* This interface will be used to template the used of delegated * Lists to require the implementation of a push, pop, isEmpty,
* size, and setCapacity methods.
* 
* @param <E> is the element that the stack will manage
* @author Peter Holt
*/
public interface Stack<E> {

	/**
	* Adds the element to the top of the stack
	* If there is no room (capacity has been reached), an IllegalArgumentException is thrown
	* @param element is the element to be added to the stack
	* @throws IllegalArgumentException If there is no room (capacity has been reached)
	*/
	void push(E element);
	
	
	/**
	* Removes and returns the element at the top of the stack
	* If the stack is empty, an EmptyStackException() is thrown
	* @return returns the element at the top of the stack
	*/
	E pop();
	
	
	/**
	* Returns true if the stack is empty
	* @return Returns true if the stack is empty
	*/
	boolean isEmpty();
	
	/**
	* Returns the number of elements in the stack
	* @return Returns the number of elements in the stack
	*/
	int size();
	
	/**
	 * Sets the stack’s capacity to the provided integer value
	 * If the actual parameter is negative or if it is less than 
	 * the number of elements in the stack, an 
	 * IllegalArgumentException is thrown
	 * @param capacity is the integer that the capacity is to be set to
	 * @throws IllegalArgumentException If the actual parameter is negative or if it is less than 
	 * the number of elements in the stack
	 */
	void setCapacity(int capacity);
	
}
