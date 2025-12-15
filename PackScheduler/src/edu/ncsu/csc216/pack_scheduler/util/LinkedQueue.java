package edu.ncsu.csc216.pack_scheduler.util;

import java.util.NoSuchElementException;

/**
 * Class handles managing queues using linkedLists rather that arrays
 * @author Colby Chamblin
 * @author Peter Holt
 * @author Srikar Donepudi
 * @param <E> the element type for the queue
 */
public class LinkedQueue<E> implements Queue<E> {

	/** The list of elements */
	private LinkedAbstractList<E> list;
	
	/**
	 * constructs a LinkedQueue object with an input capacity
	 * @param capacity the initial capacity value for the list
	 */
	public LinkedQueue(int capacity) {
		super();
		list = new LinkedAbstractList<E>(capacity);
	}
	
	/**
	 * This method adds elements to the queue, i.e. adds a ListNode to
	 * the end of the LinkedList
	 * @param element is the element to be added to the queue
	 * @throws IllegalArgumentException If there is no room (capacity has been reached)
	 */
	@Override
	public void enqueue(E element) {
		list.add(list.size(), element);
	}

	/**
	 * This method removes and Item from the front of the queue i.e. the 
	 * front ListNode from the linked list.
	 */
	@Override
	public E dequeue() {
		if(isEmpty()) {
			throw new NoSuchElementException("");
		}
		return list.remove(0);
	}

	/**
	 * This method checks if the queue is empty via 
	 * checking the underlying LinkedList is empty
	 */
	@Override
	public boolean isEmpty() {
		return list.size() == 0;
		
	}

	
	/**
	 * This method returns the size of the queue/ the
	 * underlying LinkedList
	 */
	@Override
	public int size() {
		return list.size();
	}

	
	/**
	 * This method sets the maximum capacity for the queue / the 
	 * LinkedList
	 * @param capacity is the integer to which capacity will be set.
	 */
	@Override
	public void setCapacity(int capacity) {
		list.setCapacity(capacity);
	}
	
}
