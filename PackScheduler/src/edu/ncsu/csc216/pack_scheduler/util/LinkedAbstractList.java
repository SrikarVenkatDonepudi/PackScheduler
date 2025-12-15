package edu.ncsu.csc216.pack_scheduler.util;

import java.util.AbstractList;


/**
 * This class manages objects within ListNodes to maintain a LinkedList. 
 * It extends the AbstractList Interface and provides methods to add, remove, set,
 * and get.
 * @author Ian Patrick
 * @author Peter Holt
 * @param <E> The element type of the custom linked list
 */
public class LinkedAbstractList<E> extends AbstractList<E> {
	
	/** Private field that contains the size of the list */
	private int size;
	/** Private field for list's capacity */
	private int capacity;
	/** Private reference to the front ListNode of the LinkedList */ 
	private ListNode front = new ListNode(null);
	/** Private reference to the back ListNode of the LinkedList */ 
	private ListNode back;
	
	/**
	 * Constructor for the LinkedAbstractList class.
	 * Takes in a capacity parameter to set as the capacity of the list.
	 * Throws an IAE if the cap parameter is less than 0.
	 * @param cap the capacity of the list to set
	 * @throws IllegalArgumentException if the capacity is less than 0
	 */
	public LinkedAbstractList(int cap) {
		size = 0;
		if (cap < 0) throw new IllegalArgumentException();
		capacity = cap;
	}
	
	/**
	 * Sets the capacity of the LinkedList to the specified parameter.
	 * @param cap the capacity of the list to set
	 * @throws IllegalArgumentException if the capacity is less than the current list size
	 */
	public void setCapacity(int cap) {
		if (cap < size || cap < 0) throw new IllegalArgumentException();
		capacity = cap;
	}
	
	/**
	 * Returns the current size of the list.
	 * Overrides the default implementation from AbstractList so it retrieves the local
	 * size field.
	 * @return the size of the list
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * Returns the element at the specified index.
	 * Overrides the default implementation from the AbstractList class
	 * so that element of type E is returned.
	 * @param idx the index of the element to return
	 * @return the element at the specified index
	 * @throws IndexOutOfBoundsException if the index give is
	 * outside of the valid range of indexes for the LinkedList
	 */
	@Override
	public E get(int idx) {
		if (idx < 0 || idx >= size) throw new IndexOutOfBoundsException();
		ListNode current = front;
		for (int i = 0; i < idx; i++) {
			current = current.next;
		}
		return current.data;
	}
	
	/**
	 * Overrides the default set method from AbstractList such
	 * that duplicates are not allowed. Sets the element at the 
	 * specified index to the e parameter. Returns the element 
	 * that was overwritten.
	 * @param idx the index of the element to overwrite
	 * @param e the element to replace the element at the specified index
	 * @return the element that was overwritten
	 * @throws NullPointerException if the e parameter is null
	 * @throws IndexOutOfBoundsException if the index of the element to set is outside of the valid range
	 * @throws IllegalArgumentException if the element to set is a duplicate of an 
	 * element that is already present in the list
	 */
	@Override
	public E set(int idx, E e) {
		if (e == null) throw new NullPointerException();
		if (idx < 0 || idx >= size) throw new IndexOutOfBoundsException();
		
		ListNode current = front;
		for (int i = 0; i < size; i++) {
			if (e.equals(current.data)) throw new IllegalArgumentException();
			current = current.next;
		}
		
		current = front;
		for (int j = 0; j < idx; j++) {
			current = current.next;
		}
		E holder = current.data;
		current.data = e;
		return holder;
	}
	
	/**
	 * Overrides the default add method from AbstractList such that
	 * a duplicate element cannot be added. 
	 * @param idx the index of the element to add
	 * @param e the element to add at the specified index
	 * @throws NullPointerException if the element specified is null
	 * @throws IndexOutOfBoundsException if the index of the element to add is outside of the valid range
	 * @throws IllegalArgumentException if the element to add is a duplicate of an or...
	 * if the list is  already at capacity 
	 */
	@Override
	public void add(int idx, E e) {
		if (e == null) throw new NullPointerException();
		if (size == capacity || contains(e)) throw new IllegalArgumentException();
		if (idx < 0 || idx > size) throw new IndexOutOfBoundsException();
		
		if (idx == 0 && size == 0) {
			front = new ListNode(e, front);
			back = front;
		} else if(idx == 0 ) {
			front = new ListNode(e, front);
		} else if (idx == size) {
			back.next = new ListNode(e);
			back = back.next;
		}
		else {
			ListNode prev = front;
			for (int i = 0; i < idx - 1; i++) {
				prev = prev.next;
			}
			prev.next = new ListNode(e, prev.next);
		}
		
//		if( front == null || front.data == null) {
//		front = new ListNode(e);
//		back = front;
//		} else {
//			back.next = new ListNode(e);
//			back = back.next;
//		}
		
		size++;
	}
	
	/**
	 * Removes and returns the element of the given index.
	 * @param idx the index of the element to remove
	 * @return the removed element
	 * @throws IndexOutOfBoundsException if the index of the element
	 * to remove is outside of the valid range
	 */
	@Override
	public E remove(int idx) {
	    // Check for valid index
	    if (idx < 0 || idx >= size) throw new IndexOutOfBoundsException();
	    
	    E removedData;
	    
	    // Special case: removing the first element (idx = 0)
	    if (idx == 0) {
	        removedData = front.data;
	        front = front.next;
	    } else if ( idx == size - 1) {
	    	ListNode current = front;
	    	while(current.next.next != null) {
	    		current = current.next;
	    	}
	    	
	    	back = current;
	    	removedData = back.next.data;
	    	back.next = null;
	    }
	    // General case: removing an element at position > 0
	    else {
	        ListNode current = front;
	        // Traverse to the node BEFORE the one we want to remove
	        for (int i = 0; i < idx - 1; i++) {
	            current = current.next;
	        }
	        removedData = current.next.data;
	        current.next = current.next.next;
	    }
	    // decrement and return
	    size--;
	    return removedData;
	}
	
	/**
	 * This class allow for the instantiation of list nodes to be used in the
	 * outer LinkedList class, each node will store a generic Object and a reference to the next
	 * generic object in the LinkedList.
	 */
	private class ListNode { 
		/** the field that contains the information of the list node */
		private E data;
		/** The reference to the next ListNode in the LinkedAbstractList */
		private ListNode next;
		
		/**
		 * Single parameter constructor for a List node. 
		 * Sets the next reference to null.
		 * @param data the value to be assigned to the list node data field
		 */
		public ListNode(E data) {
			this(data, null);
		}
		
		/**
		 * Fully parameterized constructor for a List node.
		 * Sets the next reference to the ListNode that was passed in
		 * as a parameter.
		 * @param data the value to be assigned to the list node data field
		 * @param next the ListNode to be set as the next reference
		 */
		public ListNode(E data, ListNode next) {
			this.data = data;
			this.next = next;
		}
	}

	
}
