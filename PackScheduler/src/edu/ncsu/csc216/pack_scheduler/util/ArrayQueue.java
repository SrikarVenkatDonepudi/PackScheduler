package edu.ncsu.csc216.pack_scheduler.util;

import java.util.NoSuchElementException;

/**
 * ArrayQueue handles ArrayList implementation with Queue
 * @author Colby Chamblin
 * @author Peter Holt
 * @author Srikar Donepudi
 * @param <E> the element to be used in the list
 */
public class ArrayQueue<E> implements Queue<E> {

	/** The list of elements */
	private ArrayList<E> list;
	
	/** The capacity for the current list */
	private int capacity;
	
	/**
	 * constructs a LinkedQueue object with an input capacity
	 * @param capacity the initial capacity value for the list
	 */
	public ArrayQueue(int capacity) {
		super();
		list = new ArrayList<E>();
		this.setCapacity(capacity);
	}
	
	/**
	 * This method adds elements to the queue, i.e. adds an element to
	 * the ArrayList
	 * @param element is the element to be added to the queue
	 * @throws IllegalArgumentException If there is no room (capacity has been reached)
	 */
	@Override
	public void enqueue(E element) {
		if (list.size() >= capacity) {
			throw new IllegalArgumentException();
		}
		list.add(list.size(), element);
	}

	/**
	 * This method removes and Item from the front of the queue i.e. the element from
	 * the ArrayList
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
	 * checking the underlying ArrayList is empty
	 */
	@Override
	public boolean isEmpty() {
		return list.size() <= 0;
		
	}

	/**
	 * This method returns the size of the queue/ the
	 * underlying ArrayList
	 */
	@Override
	public int size() {
		return list.size();
	}

	/**
	 * This method sets the maximum capacity for the queue / the 
	 * ArrayList
	 * @param capacity is the integer to which capacity will be set.
	 */
	@Override
	public void setCapacity(int capacity) {
		if (capacity < list.size() || capacity < 0) throw new IllegalArgumentException();
		this.capacity = capacity;
	}
	
}
