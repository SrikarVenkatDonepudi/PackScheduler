package edu.ncsu.csc216.pack_scheduler.util;

import java.util.EmptyStackException;

/**
 * This class implements the Stack interface to manage a Stack that
 * delegates to the LinkedAbstractList Class
 * @param <E> are the generic object types this class will manage
 * @author Peter Holt
 */
public class LinkedStack<E> implements Stack<E> {
	
	/**
	 * This ArrayList delegates the ArrayStacks needed
	 * functionality to the ArrayList.
	 */
	private LinkedAbstractList<E> stack;

	
	
	
	/**
	* This method constructs the LinkedStack and
	* sets the capacity to the passed integer parameter
	* value
	* @param capacity is the integer that the capacity will
	* be set to
	*/
	LinkedStack(int capacity){
		stack = new LinkedAbstractList<E>(capacity);
	}
	
	
	
	/**
	* Adds the element to the top of the stack
	* If there is no room (capacity has been reached), an IllegalArgumentException is thrown
	* @param element is the element to be added to the stack
	* @throws IllegalArgumentException If there is no room (capacity has been reached)
	*/
	@Override
	public void push(E element) {
//		if(size() >= stack.) {
//			throw new IllegalArgumentException(); 
//		}
		stack.add(element);
	}
	
	
	/**
	* Removes and returns the element at the top of the stack
	* If the stack is empty, an EmptyStackException() is thrown
	* @return returns the element at the top of the stack
	* @throws EmptyStackException If the stack is empty.
	*/
	@Override
	public E pop() {
		if(isEmpty()) {
			throw new EmptyStackException();
		}
		return stack.remove(size() - 1);
	}
	
	
	/**
	* Returns true if the stack is empty
	* @return Returns true if the stack is empty
	*/
	@Override
	public boolean isEmpty() {
		return stack.size() == 0;
	}
	
	/**
	* Returns the number of elements in the stack
	* @return Returns the number of elements in the stack
	*/
	@Override
	public int size() {
		return stack.size();
		
	}
	
	/**
	* Sets the stack’s capacity to the provided integer value
	* If the actual parameter is negative or if it is less than 
	* the number of elements in the stack, an 
	* IllegalArgumentException is thrown
	* @param capacity is the integer that the capacity is to be set to
	* @throws IllegalArgumentException If the actual parameter is negative or if it is less than 
	* the number of elements in the stack
	*/
	@Override
	public void setCapacity(int capacity) {
		if(capacity < 0 || capacity < size()) {
			throw new IllegalArgumentException(); 
		}
		stack.setCapacity(capacity);
	}
	
	

}
