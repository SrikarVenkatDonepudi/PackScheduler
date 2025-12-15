package edu.ncsu.csc216.pack_scheduler.util;

/**
 * This class create a recursive Linked List and provides methods for
 * adding, removing and setting new elements in the list. Duplicate and null elements
 * are not allowed in the list.
 * @param <E> is the generic element type that the list will manage
 * @author Peter Holt
 * @author Srikar Donepudi
 */
public class LinkedListRecursive<E> {
	
	/**This is the current size of the recursive linked list*/
	private int size;
	
	/** This node is the front of list*/
	private ListNode front;
	
	
	/**
	 * This constructs a LinkedList with the front node set to null and sets size  equal to 0
	 * 
	 */
	public LinkedListRecursive(){
		front = null;
		size = 0;
	}
	
	/**
	 * This method returns true if the size of the list is 0
	 * @return true if the size of the list is 0
	 */
	public boolean isEmpty() {

		return size == 0;
	}
	
	/**
	 * This method returns the size of the list
	 * @return the size of the list
	 */
	public int size() {
		return size;
	}
	
	
	/**
	 * This method adds the element passed in as a parameter so long as the element is not a duplicate
	 * throws IllegalArgumentException if the element to be added is a duplicate if of a element already in the list
	 * @param element the element to be added to the list in a new ListNode
	 * @return true If the element was added successfully
	 * @throws IllegalArgumentException if the element to be added is a duplicate if of a element already in the list
	 */
	public boolean add(E element) {
		if(front == null) {
			front = new ListNode(element, null);
			size++;
			return true;
		}
		if(front.contains(element)) {
			throw new IllegalArgumentException();
		}
		 
		add(size, element);
//		size++;
		return true;
		
		
	}

	/**
	 * This method adds the element passed in as a parameter so long as the element is not a duplicate
	 * throws exception if the element to be added is a duplicate, the element to be added is null
	 * or the index the element is to be added at is out of bounds.
	 * @param idx the index at which to add the new element to the list
	 * @param element the element to be added to list
	 * @throws IllegalArgumentException if the element to be added is a duplicate if of a element already in the list
	 * @throws IndexOutOfBoundsException if the index for the element to be added at is out of bounds
	 * @throws NullPointerException if the element to be added to the list is null
	 */
	public void add(int idx, E element) {
//		if(front == null) {
//			front = new ListNode(element, null);
//			size++;
//			return;
//		}
		if(front != null && front.contains(element)) {
			throw new IllegalArgumentException();
		}
		if(idx < 0 || idx > size) {
			throw new IndexOutOfBoundsException();
		}
		
		if(element == null) {
			throw new NullPointerException();
		}
		
		// if the front node is the one to be added
		if(idx == 0) {
			front = new ListNode(element, front);
			size++;
			return;
		}
		
		front.add(idx - 1, element);
		size++;
		
	}
	
	
	/**
	 * This method retrieves the data stored in the list at the provided index
	 * @param idx is the index from which to retrieve the data/element
	 * @return the data/element from the node at the index provided
	 * @throws IndexOutOfBoundsException if the index for the element to be added at is out of bounds
	 */
	public E get(int idx) {
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException();
		}
		
		return front.get(idx);
		
	}
	
	/**
	 * This method remove the ListNode from the list that contains the element specified
	 * in the parameter
	 * @param element the element to remove from the list
	 * @return true if the element was successfully removed
	 * @throws NullPointerException if the element to be added to the list is null
	 */
	public boolean remove(E element) {
		if(isEmpty()) {
			return false;
		}
		if(front.data == element) {
			front = front.next;
			size--;
			return true;
		}
		
	
		
		boolean removeSuccess =  front.remove(element);
		if(removeSuccess) {
			size--;
		}
		return removeSuccess;
	}
	
	
	/**
	 * This method removes the element at the specified index and returns it to the caller
	 * @param idx the index to remove from the list
	 * @return the element that was  removed at the index
	 * @throws IndexOutOfBoundsException if the index for the element to be added at is out of bounds
	 */
	public E remove(int idx) {
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException();
		}
		
		if(idx == 0) {
			E elementReturn = front.data;
			front = front.next;
			size--;
			return elementReturn;
		}
		
		
		E removed = front.remove(idx - 1);
		size--;
		return removed;
	}
	
	
	/**
	 * This method sets the element for the node at the provided index to
	 * the provided element
	 * @param idx is the index to set the element at
	 * @param element the element to replace the current element with at the provided index
	 * @return the element that was written over in the when setting the new element at the index.
	 * @throws IndexOutOfBoundsException if the index for the element to be added at is out of bounds
	 * 
	 */
	public E set(int idx, E element) {
		if(element == null) {
			throw new NullPointerException();
		}
		if(idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException();
		}
		E current = get(idx);
		if (!element.equals(current) && contains(element)) {
			throw new IllegalArgumentException();
		}
		
		return front.set(idx, element);
		
	}
	
	/**
	 * This method checks if the provided element already exist in the
	 * list and returns true if found in the list
	 * @param element the element to check against the list to find duplicate
	 * @return returns true if a element matching the provided element is found in the list
	 */
	public boolean contains(E element) {
		if(front == null || size == 0) {
			return false;
		}
		
		return front.contains(element);
	}
	
	/**
	 * This class is creates ListNodes to hold the element and a next reference
	 * to both the previous and next ListNode in the LinkedList.
	 * @author Peter Holt
	 */
	private class ListNode {
		
		/**the data in the node */
		private E data;
		
		/**the next node in the list */
		private ListNode next;
		
		
		/**
		 * This builds a ListNode to hold the data with a next reference
		 * @param data the element that the ListNode will store
		 * @param next a reference to the ListNode that comes after this one
		 */
		public ListNode(E data, ListNode next) {
			this.data = data;
			this.next = next;
		}
		
		/**
		 * This method adds the element at the provided index through
		 * a recursive call to itself
		 * @param idx the index to add the  element at
		 * @param element the element to add to the list
		 */
		public void add(int idx, E element) {
			//Base case
			if(idx == 0) {
				next = new ListNode(element, next);
			} 
			// recursive case
			else {
				next.add(idx - 1, element);
			}
		}
		
		/**
		 * This method retrieves the element at the specified index through a
		 * recursive call to itself
		 * @param idx is the index to retrieve the element from
		 * @return the element at the index
		 */
		public E get(int idx) {
			
			//Base case
			if(idx == 0) {
				return this.data;
			} 
			// recursive case
			else {
	
				return next.get(idx - 1); 
			}
		}
		
		/**
		 * This method removes the ListNode from list with the
		 * matching element
		 * @param element the element that will be removed from the list
		 * @return returns true if the element was able to be removed
		 */
		public boolean remove(E element) {
			if(this.next == null) {
				return false;
			}
			if(this.next.data.equals(element)) {
				this.next = this.next.next;
				return true;
			} else {
				return next.remove(element);
			}
			
			
		}
		
		/**
		 * Removes the element at the specified index in the list
		 * @param idx the index for the element to remove from the list
		 * @return the element that removed from the list
		 */
		public E remove(int idx) {
			if(this.next == null) {
				return null;
			}
			
			//Base case
			if(idx == 0) {
				E dataReturn = next.data;
				next = next.next;
				return dataReturn;
			} 
			// recursive case
			else {
				return next.remove(idx - 1);
			}
		}
	
		/**
		 * This method recursively calls itself reducing the
		 * index each time to traverse the list and when the 
		 * correct node is reached the element for that ListNode is
		 * replaced.
		 * @param idx the index to replace the element at
		 * @param element the element to put into the List replacing the current element
		 * @return the element removed from the list at the index
		 */
		public E set(int idx, E element) {
			//Base case
			if(idx == 0) {
				E setReturn = this.data;
				this.data = element;
				return setReturn;
			} 
			// recursive case
			else {
				return next.set(idx - 1, element);
			}
		}
		
		/**
		 * This method checks each element in the list recursively to 
		 * see if the list contains the element passed in.
		 * @param element the element to check for in the list.
		 * @return true if the element was found in the list.
		 */
		public boolean contains(E element) {
			
			
//			if(this.data.equals(element)) {
//				return true;
//			} else {
//				if(next == null) {
//					return false;
//				} else {
//					return next.contains(element);
//
//				}
//				return !(next == null) && next.contains(element);
//			}
			
			return this.data.equals(element) || !(next == null) && next.contains(element);
			
		}
		
		
		
	}
		
}

