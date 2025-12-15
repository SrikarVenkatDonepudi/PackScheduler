package edu.ncsu.csc216.pack_scheduler.util;

/**
 * Queue interface stored the generic methods of a queue implementation.
 * @author Colby Chamblin
 * @author Peter Holt
 * @author Srikar Donepudi
 * @param <E> the generic element used in the queue
 */
public interface Queue<E> {

	/**
	 * Adds an element to the queue
	 * @param element to add to the queue
	 * @throws IllegalArgumentException If there is no room (capacity has been reached)
	 */
	void enqueue(E element);
	
	/**
	 * removes an element from the from of the queue
	 * @return the element at the front of the queue
	 */
	E dequeue();
	
	/**
	 * checks to see if the queue is empty or not
	 * @return true if the queue is empty, false otherwise
	 */
	boolean isEmpty();
	
	/**
	 * returns the size of the current queue
	 * @return the number of elements in the queue
	 */
	int size();
	
	/**
	 * sets the capacity of the queue to the given input
	 * @param capacity the number to set the capacity of the queue to
	 */
	void setCapacity(int capacity);
}
