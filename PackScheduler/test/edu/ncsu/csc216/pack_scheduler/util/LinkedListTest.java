package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.jupiter.api.Assertions.*;



import org.junit.jupiter.api.Test;

/**
 * This Test Class tests the LinkedList Class and its methods
 * @author Peter Holt
 */
class LinkedListTest {

	
	/**
	 * This tests for the proper functioning of the add and remove methods of
	 * LinkedList and LinkedListIterator. 
	 */
	@Test
	void addAndRemoveTest() {
		LinkedList<String> list = new LinkedList<String>();
		list.add(0, "one");
		list.add(0, "two");
		list.add(0, "three");
		list.add(0, "four");
		
		assertEquals("four", list.get(0));
		assertEquals("three", list.get(1));
		assertEquals("two", list.get(2));
		assertEquals("one", list.get(3));
		
		
		list.remove(0);
		
		assertEquals("three", list.get(0));
		assertEquals("two", list.get(1));
		assertEquals("one", list.get(2));
		
		assertThrows(IllegalArgumentException.class, () -> list.add(0, "one"));
		
		LinkedList<String> list2 = new LinkedList<String>();
		
		list2.add("one");
		assertEquals("one", list2.get(0));
		list2.add("two");
		assertEquals("two", list2.get(1));
		list2.add("three");
		assertEquals("three", list2.get(2));
		list2.add("four");
		assertEquals("four", list2.get(3));
		
		assertEquals("one", list2.get(0));
		assertEquals("two", list2.get(1));
		assertEquals("three", list2.get(2));
		assertEquals("four", list2.get(3));
	}
	
	
	/**
	 * This tests for the proper functioning of the set methods of
	 * LinkedList and LinkedListIterator.
	 */
	@Test
	void setTest() {
		LinkedList<String> list = new LinkedList<String>();
		list.add(0, "one");
		list.add(1, "two");
		list.add(2, "three");
		list.add(3, "four");
		
		assertEquals("four", list.get(3));
		assertEquals("three", list.get(2));
		assertEquals("two", list.get(1));
		assertEquals("one", list.get(0));
		
		
		
		list.remove(0);
		
		
		assertEquals("four", list.get(2));
		assertEquals("three", list.get(1));
		assertEquals("two", list.get(0));
		
		assertThrows(IllegalArgumentException.class, () -> list.add(0, "two"));
		
		list.set(0, "five");
		assertEquals("five", list.get(0));
		
		list.add(2, "one");
		
		assertEquals("four", list.get(3));
		assertEquals("one", list.get(2));
		assertEquals("three", list.get(1));
		assertEquals("five", list.get(0));
		
		assertTrue(list.listIterator(0).hasNext());
		assertTrue(list.listIterator(1).hasNext());
		assertTrue(list.listIterator(1).hasPrevious());
		
		assertEquals("three", list.listIterator(1).next());
		assertEquals("five", list.listIterator(1).previous());

	}

	
}
