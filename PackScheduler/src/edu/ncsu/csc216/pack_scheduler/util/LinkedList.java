package edu.ncsu.csc216.pack_scheduler.util;

import java.util.AbstractSequentialList;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * This Class is a Linked List that extends AbstractSequentialList
 * and does not allow duplicate or null elements to be added.
 * @param <E> is the generic element type that the list will manage
 * @author Peter Holt
 */
public class LinkedList<E> extends AbstractSequentialList<E> {

	/** This keeps track of the size of the LinkedList*/
	private int size;
	
	
	/** This ListNode is the first in the LinkedList*/
	public ListNode front;
	
	/** This ListNode it the last in the LinkedList*/
	public ListNode back;
	
	/**
	 * This method constructs the LinkedList
	 */
	public LinkedList() {
		front = new ListNode(null);
		back = new ListNode(null, front, null);
		front.next = back;
	
		size = 0;
	}
	
	/**
	 * This method constructs a list iterator and positions it in front
	 * of the element at the given index (one before
	 * @param idx the index that the iterator should be before when made
	 * @return ListIterator is the generic element that the List Iterator helps manage
	 */
	public ListIterator<E> listIterator(int idx){
		return new LinkedListIterator(idx);
	}

	/**
	 * This method adds elements to the Linked List after checking 
	 * whether those elements are a duplicate of something already in the
	 * list or the element is null. If neither are true then the  element
	 * is added to the LinkedList.
	 * @param idx is the index at which the element should be added to the linked
	 * list
	 * @param value is the element that will be added to the linkedList
	 * @throws IllegalArgumentException when input value is null a duplicate element
	 * IAE for null is thrown at the the LinkedListIterator add method and passed here.
	 * 
	 */
	@Override
	public void add(int idx, E value) {
		
		
		if(size != 0) {
			ListNode current = front.next;
			for(int i = 0; i < size; i++) {
				if(current.data.equals(value)) {
					throw new IllegalArgumentException("duplicate element");
				}
				current = current.next;
			}
		}

		super.add(idx, value);
	}
	
	/**
	 * This method returns the size of the linked list
	 * @return the size of the LinkedList via the size field
	 */
	public int size() {
		return size;
	}
	
	/**
	 * This method replaces the last element returned by next() or previous() 
	 * with the specified element (optional operation). This call can be made 
	 * only if neither remove() nor add(E) have been called after the last 
	 * call to next or previous.
	 * @param idx the index of the node to set the new data in
	 * @param value is the value to replace the data at the indexed node with
	 * @throws IllegalArgumentException if value to replace with data at index is null.
	 * @throws IndexOutOfBoundsException if size is zero
	 */
	@Override
	public E set(int idx, E value) {
		if(size == 0) throw new IndexOutOfBoundsException();
		if(size != 0) {
			ListNode current = front.next;
			for(int i = 0; i < size; i++) {
				if(current.data.equals(value)) {
					throw new IllegalArgumentException("duplicate element");
				}
				current = current.next;
			}
		}
		return super.set(idx, value);
	}



	/**
	 * This class is creates ListNodes to hold the element and a reference
	 * to both the previous and next ListNode in the LinkedList.
	 * @author Peter Holt
	 */
	private class ListNode {
		
		/**the data in the node */
		private E data;
		
		/**the next node in the list */
		private ListNode next;
		
		/**  the previous node in the list*/
		private ListNode prev;
		
		
		/**
		 * This builds a node to hold the data with no next element
		 * @param data the element that the ListNode will store
		 */
		public ListNode(E data) {
			this.data = data;
		}
		
		/**
		 * This builds a ListNode to hold the data with a next, and previous
		 * reference to the node that precedes it and the one that comes after
		 * @param data the element that the ListNode will store
		 * @param prev a reference to the ListNode that preceded this one
		 * @param next a reference to the ListNode that comes after this one
		 */
		public ListNode(E data, ListNode prev, ListNode next) {
			this.data = data;
			this.prev = prev;
			this.next = next;
		}
		
		
		
	}
	
	/**
	 * This class constructs and moves a ListIterator along the LinkedList
	 * @author Peter Holt
	 */
	private class LinkedListIterator implements ListIterator<E> {
		
		/**Represents the ListNode that would be returned on a call to previous()*/
		private ListNode prev;
		
		/** Represents the ListNode that would be returned on a call to next()*/
		private ListNode next;
		
		/** The index that would be returned on a call to previousIndex()*/
		private int previousIndex;
		
		/** The index that would be returned on a call to nextIndex()*/
		private int nextIndex;
		
		/**
		 * represents the ListNode that was returned on the last call
		 * to either previous() or next() or null if a call to previous()
		 * or next() was not the last call on the ListIterator 
		*/
		private ListNode lastRetrieved;
		
		/**
		 * This method constructs the LinkedListIterator and moves
		 * the iterator so that the index passed as the parameter it
		 * the next field of the iterator and sets last retrieved to null.
		 * @param index is the index that the iterator should be moved just 
		 * before and have as its next field
		 * @throws IndexOutOfBoundsException if the index is not within the 
		 * bounds of the LinkedList
		 */
		public LinkedListIterator(int index) {
			if(index < 0 || index > size) {
				throw new IndexOutOfBoundsException("");
			}
			
			prev = front;
			next = front.next;
			previousIndex = -1;
			nextIndex = 0;
			
			for(int i = 0; i < index; i++) {
				prev = prev.next;
				next = next.next;
				previousIndex += 1;
				nextIndex += 1;
			}
			
			lastRetrieved = null;
			
//			By implementing the padding of a lead and trailing ListNode
//			with null data, you ensure that previous points to the 
//			ListNode with null data when the LinkedListIterator is at
//			the front of the list and that next points to the ListNode
//			with null data when the LinkedListIterator is at the end of 
//			the list.
		}
		
		/**
		 * This method returns if the LinkedList has a next element
		 * @return true if the LinkedList has a next element in the list
		 */
		public boolean hasNext() {
			return next.data != null;
		}
		
		/**
		 * Retrieves the data of the next node and moves the iterator and
		 * the previous and next index forward.
		 * @return the object the iterator is pointing at
		 * @throws NoSuchElementException if next element does not exist
		 */
		public E next() {
			if(!hasNext()) {
				throw new NoSuchElementException("Next is null.");
			}
			E data = next.data;
			lastRetrieved = next;
			prev = next;
			next = next.next;
			nextIndex += 1;
			previousIndex += 1;
			return data;
		}
		
		/**
		 * Determines if the iterator has a node that is part of the main list behind it or not
		 * @return true if the iterator is pointing to a node, false if it's pointing to null
		 */
		public boolean hasPrevious() {
			return prev.data != null;
		}
		
		/**
		 * Retrieves the data at the previous node of the iterator and moves the iterator
		 * and the next and previous indexes back one.
		 * @return the object the previous field of the iterator is pointing at
		 * @throws NoSuchElementException if previous element does not exist
		 */
		public E previous() {
			if(!hasPrevious()) {
				throw new NoSuchElementException("Previous is null.");
			}
			E data = prev.data;
			lastRetrieved = prev;
			prev = prev.prev;
			nextIndex--;
			previousIndex--;
			return data;
		}
		
		/**
		 * Gets the next index of the iterator
		 * @return the index of the element in front of the iterator
		 */
		public int nextIndex() {
			return nextIndex;
		}
		
		/**
		 * Gets the previous index of the iterator
		 * @return the index of the element behind the iterator
		 */
		public int previousIndex() {
			return previousIndex;
		}
		
		/**
		 * Removes the element returned by the last call [next() or previous()]
		 * @throws IllegalStateException if lastRetrieved is null.
		 */
		public void remove() {
			if (lastRetrieved == null) {
				throw new IllegalStateException();
			} else {
				ListNode temp = lastRetrieved.prev;
				temp.next = lastRetrieved.next;
				temp = lastRetrieved.next;
				temp.prev = lastRetrieved.prev;
				size--;
				lastRetrieved = null;
			}
		}
		
		/**
		 * Modifies the element returned by the last call [next() or previous()]
		 * @param data is the element to change the node to
		 * @throws IllegalStateException if last retrieved is null
		 * @throws NullPointerException if the data to be set is null
		 */
		public void set(E data) {
			
			if (lastRetrieved == null) throw new IllegalStateException();
			if (data == null) throw new NullPointerException();
			
			lastRetrieved.data = data;
		}
		
		/**
		 * This method will insert the element before the element 
		 * that would be returned by next(). And increment size.
		 * If the list contains no elements, the new element becomes the
		 * sole element on the list.) The new element is inserted before 
		 * the implicit cursor: a subsequent call to next would be unaffected, 
		 * and a subsequent call to previous would return the new element. 
		 * (This call increases by one the value that would be returned by 
		 * a call to nextIndex or previousIndex.)
		 * @param data the data that the new node to be added will contain
		 * @throws NullPointerException if the data to be added is null
		 */
		@Override
		public void add(E data) {
			if(data == null) {
				throw new NullPointerException();
			}
			ListNode insertNode = new ListNode(data, prev, next);
//		
			prev.next = insertNode;
			next.prev = insertNode;
			prev = insertNode;
			nextIndex += 1;
			previousIndex += 1;
				
			
			size++;
			lastRetrieved = null;
		}

	}
	
	
	
}
