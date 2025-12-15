package edu.ncsu.csc216.pack_scheduler.util;

import java.util.AbstractList;

/**
 * This class is a custom implementation of an ArrayList which allows for
 * getting, adding, setting, removing, and checking the size.
 * @param <E> The elements of the array list
 * @author Peter Holt
 */
public class ArrayList<E> extends AbstractList<E> {
	
	/** This is the starting size of the Array List*/
	private static final int INIT_SIZE = 10;
	
	/** This is the base array that the ArrayList is based on*/
	private E[] list;

	/** This is the current size of the array "list"*/
	private int size;
	
	/**
	 * This method Constructs the ArrayList Object
	 */
	@SuppressWarnings("unchecked")
	public ArrayList() {
		list = (E[]) new Object[INIT_SIZE];
		size = 0;
		
	}
	
	/**
	 * This method returns the size of the Array
	 * @return the size of the array
	 */
	public int size() {
		return size;
	}
	
	/**
	 * This method adds an element to the ArrayList
	 * @param idx is the index where the element should be added
	 * @param element the element to add
	 * @throws IllegalArgumentException if the element to be added to the array is a duplicate
	 * @throws NullPointerException if the element to be added is null
	 * @throws IndexOutOfBoundsException if the index for the element to be added at is outside the 
	 * valid range.
	 */
	public void add(int idx, E element) {
		growArray();
		if(element == null) {
			throw new NullPointerException();
		} 
		if(idx < 0 || idx > size){
			throw new IndexOutOfBoundsException();
			
		}
		
		for(int j = 0; j < size(); j++) {
			if(element.equals(list[j])){
				throw new IllegalArgumentException();
			}
		}
		
		for(int i = size() - 1; i >= idx; i--) {
			list[i + 1] = list[i];
		}
		list[idx] = element;
		size++;
	}
	
	/**
	 * This method doubles the size of the list array if the 
	 * size is equal to or larger than the current capacity
	 */
	@SuppressWarnings("unchecked")
	private void growArray() {
		if(size() >= list.length) {
			E[] listReplacement = (E[]) new Object[list.length * 2];
			
			for(int i = 0; i < size(); i++) {
				listReplacement[i] = list[i];
			}
			
			list = listReplacement;
		}
		
	}
	
	
	/**
	 * This method removes an element from the ArrayList
	 * @param idx is the index where the element should be removed
	 * @return The element that was removed
	 * @throws IndexOutOfBoundsException if the index for the element to be removed 
	 * from is outside the valid range.
	 */
	public E remove(int idx) {
		growArray();
		
		if(idx < 0 || idx >= size){
			throw new IndexOutOfBoundsException();
			
		}
		
		E holder = list[idx];
		
		for(int i = idx; i < size() - 1; i++) {
			list[i] = list[i + 1];
		}
		list[size() - 1] = null;
		
		size--;
		return holder;
	}
	
	/**
	 * Method that replaces the element at a specified index
	 * with the specified element. Also returns the original element.
	 * @param idx the index of the element to set
	 * @param element the element to set at the index
	 * @return the original element at the index
	 * @throws IllegalArgumentException if the element to be set is a duplicate
	 * @throws IndexOutOfBoundsException if the index for the element to be set
	 * is outside the valid range
	 */
	public E set(int idx, E element) {
		if (idx < 0 || idx >= size) throw new IndexOutOfBoundsException();
		
		for(int j = 0; j < size(); j++) {
			if(element.equals(list[j])){
				throw new IllegalArgumentException();
			}
		}
		
		E original = list[idx];
		list[idx] = element;
		return original;
	}
	
	/**
	 * Returns the element at the specified index
	 * @param idx the index of the element to return
	 * @return the element at the specified index
	 * @throws IndexOutOfBoundsException if the index of the element to get
	 * is outside of the valid range
	 */
	public E get(int idx) {
		if (idx < 0 || idx >= size) throw new IndexOutOfBoundsException();
		
		return list[idx];
	}
	
	
}
