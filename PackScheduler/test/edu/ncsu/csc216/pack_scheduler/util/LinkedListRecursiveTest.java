package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

/**
 * This class Tests LinkedListRecursiveTest class and its methods
 * @author Peter Holt
 */
public class LinkedListRecursiveTest {

	/**
	 * This tests for the proper functioning of the add and remove methods of
	 * LinkedList and LinkedListIterator. 
	 */
	@Test
	void addAndRemoveTest() {
		LinkedListRecursive<String> list = new LinkedListRecursive<String>();
		list.add(0, "one");
		assertEquals("one", list.get(0));
		list.add(0, "two");
		assertEquals("two", list.get(0));
		list.add(0, "three");
		assertEquals("three", list.get(0));
		list.add(0, "four");
		assertEquals("four", list.get(0));
		
		assertEquals("four", list.get(0));
		assertEquals("three", list.get(1));
		assertEquals("two", list.get(2));
		assertEquals("one", list.get(3));
		
		
		list.remove(0);
		
		assertEquals("three", list.get(0));
		assertEquals("two", list.get(1));
		assertEquals("one", list.get(2));
		
		assertThrows(IllegalArgumentException.class, () -> list.add(0, "one"));
		
		LinkedListRecursive<String> list2 = new LinkedListRecursive<String>();
		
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
		LinkedListRecursive<String> list = new LinkedListRecursive<String>();
		list.add(0, "one");
		list.add(1, "two");
		list.add(2, "three");
		list.add(3, "four");
		
		assertEquals("four", list.get(3)); //two
		assertEquals("three", list.get(2)); //Four
		assertEquals("two", list.get(1)); //Three
		assertEquals("one", list.get(0)); //one
		
		
		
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
		
		assertTrue(list.contains("four"));
		assertFalse(list.contains("two"));
		
		list.remove(1);

		assertEquals("four", list.get(2)); // one
		assertEquals("one", list.get(1)); //Three
		assertEquals("five", list.get(0)); // Five
		
		list.remove("four");

		
		assertEquals("one", list.get(1)); //Three
		assertEquals("five", list.get(0)); // Five
		
		
		assertEquals(2, list.size());
		
		
		LinkedListRecursive<String> list3 = new LinkedListRecursive<String>();
		
		list3.add(0, "one");
		list3.add(1, "two");
		list3.add(2, "three");
		list3.add(3, "four");
		
		assertEquals("four", list3.get(3)); //two
		assertEquals("three", list3.get(2)); //Four
		assertEquals("two", list3.get(1)); //Three
		assertEquals("one", list3.get(0)); //one
		
		list3.remove(3);
		
		
		assertEquals("three", list3.get(2)); //Four
		assertEquals("two", list3.get(1)); //Three
		assertEquals("one", list3.get(0)); //one
		
	}

	
}
