package edu.ncsu.csc217.collections.list;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * This class tests the sorted List class
 * 
 * @author Peter Holt
 * @author Ian Patrick
 * 
 */
public class SortedListTest {

	/**
	 * Tests whether the list expands when elements are added
	 */
	@Test
	public void testSortedList() {
		SortedList<String> list = new SortedList<String>();
		assertEquals(0, list.size());
		assertFalse(list.contains("apple"));
		list.add("Banana");
		list.add("lychee");
		list.add("mango");
		list.add("mangosteen");
		list.add("dragonfruit");
		list.add("durian");
		list.add("breadfruit");
		list.add("buddhas palm");
		list.add("Kumquat");
		list.add("Longan");
		list.add("Loquat");
		
		assertEquals(11, list.size());
		
//		SortedList<String> listSorted = new SortedList<String>();
//		listSorted.add("Banana");
//		listSorted.add("breadfruit");
//		listSorted.add("buddhas palm");
//		listSorted.add("dragonfruit");
//		listSorted.add("durian");
//		listSorted.add("Kumquat");
//		listSorted.add("Longan");
//		listSorted.add("Loquat");
//		listSorted.add("lychee");
//		listSorted.add("mango");
//		listSorted.add("mangosteen");
//		
//		for(int i = 0; i < list.size(); i++) {
//			assertEquals(list.get(i), listSorted.get(i));
//		}
//		
		
		
		
		// Test that the list grows by adding at least 11 elements
		//Remember the list's initial capacity is 10
		
	}

	
	/**
	 * Tests whether elements are added in sorted order to list
	 */
	@Test
	public void testAdd() {
		SortedList<String> list = new SortedList<String>();
		
		list.add("banana");
		assertEquals(1, list.size());
		assertEquals("banana", list.get(0));
		
		list.add("breadfruit");
		list.add("dragonfruit");
		list.add("durian");
		list.add("lychee");
		list.add("mango");
		
		
		assertEquals("banana", list.get(0));
		assertEquals("breadfruit", list.get(1));
		assertEquals("dragonfruit", list.get(2));
		assertEquals("durian", list.get(3));
		assertEquals("lychee", list.get(4));
		assertEquals("mango", list.get(5));
		
		//Add to the middle
		list.add("buddhas palm");

		assertEquals("banana", list.get(0));
		assertEquals("breadfruit", list.get(1));
		assertEquals("buddhas palm", list.get(2));
		assertEquals("dragonfruit", list.get(3));
		assertEquals("durian", list.get(4));
		assertEquals("lychee", list.get(5));
		assertEquals("mango", list.get(6));
		
		//add to the front
		list.add("Apple");
		
		assertEquals("Apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("breadfruit", list.get(2));
		assertEquals("buddhas palm", list.get(3));
		assertEquals("dragonfruit", list.get(4));
		assertEquals("durian", list.get(5));
		assertEquals("lychee", list.get(6));
		assertEquals("mango", list.get(7));
		
	
		
		//add to the back
		
		list.add("mangosteen");
		
		assertEquals("Apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("breadfruit", list.get(2));
		assertEquals("buddhas palm", list.get(3));
		assertEquals("dragonfruit", list.get(4));
		assertEquals("durian", list.get(5));
		assertEquals("lychee", list.get(6));
		assertEquals("mango", list.get(7));
		assertEquals("mangosteen", list.get(8));
	
		
		
		//Test adding to the front, middle and back of the list
		
		// Test adding a null element
		assertThrows(NullPointerException.class, () -> list.add(null));
			
	
		
		assertEquals("Apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("breadfruit", list.get(2));
		assertEquals("buddhas palm", list.get(3));
		assertEquals("dragonfruit", list.get(4));
		assertEquals("durian", list.get(5));
		assertEquals("lychee", list.get(6));
		assertEquals("mango", list.get(7));
		assertEquals("mangosteen", list.get(8));
	
		
		// Test adding a duplicate element
		assertThrows(IllegalArgumentException.class, () -> 	list.add("buddhas palm"));
		
		
		assertEquals("Apple", list.get(0));
		assertEquals("banana", list.get(1));
		assertEquals("breadfruit", list.get(2));
		assertEquals("buddhas palm", list.get(3));
		assertEquals("dragonfruit", list.get(4));
		assertEquals("durian", list.get(5));
		assertEquals("lychee", list.get(6));
		assertEquals("mango", list.get(7));
		assertEquals("mangosteen", list.get(8));
	}
	
	/**
	 * Tests the error handling functionality of the get() method.
	 */
	@Test
	public void testGet() {
		SortedList<String> list = new SortedList<String>();
		
		//Since get() is used throughout the tests to check the
		//contents of the list, we don't need to test main flow functionality
		//here.  Instead this test method should focus on the error 
		//and boundary cases.
		
		assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
		list.add("apple");
		list.add("breadfruit");
        list.add("dragonfruit");
        list.add("durian");		
		assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> list.get(list.size()));
		
	}
	
	/**
	 * Test the functionality of the remove() method.
	 */
	@Test
	public void testRemove() {
		SortedList<String> list = new SortedList<String>();
		
		// Test removing from an empty list
		assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
		// Add some elements to the list - at least 4
		list.add("apple");
        list.add("breadfruit");
        list.add("dragonfruit");
        list.add("durian");     
		// Test removing an element at an index < 0
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
		// Test removing an element at size
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(list.size()));
		// Test removing a middle element
		assertEquals("dragonfruit", list.remove(2));
		
		assertEquals("apple", list.get(0));
        assertEquals("breadfruit", list.get(1));
        assertEquals("durian", list.get(2));
        
		// Test removing the last element
		assertEquals("durian", list.remove(list.size() - 1));
		
		assertEquals("apple", list.get(0));
        assertEquals("breadfruit", list.get(1));
		// Test removing the first element
        assertEquals("apple", list.remove(0));
        
        assertEquals("breadfruit", list.get(0));
		// Test removing the last element
        assertEquals("breadfruit", list.remove(0));
        assertEquals(0, list.size());
        
	}
	
	
	/**
	 * Test functionality of indexOf() method.
	 */
	@Test
	public void testIndexOf() {
		SortedList<String> list = new SortedList<String>();
		
		// Test indexOf on an empty list
		assertEquals(-1, list.indexOf("Apple"));
		// Add some elements
		list.add("apple");
		list.add("banana");
		list.add("cantaloupe");
		
		// Test various calls to indexOf for elements in the list and not in the list
		assertEquals(0, list.indexOf("apple"));
		assertEquals(1, list.indexOf("banana"));
		assertEquals(2, list.indexOf("cantaloupe"));
		assertEquals(-1, list.indexOf("pear"));
		
		
		// Test checking the index of null
		assertThrows(NullPointerException.class, () -> list.indexOf(null));
		
	}
	
	/**
	 * Test the functionality of the clear method.
	 */
	@Test
	public void testClear() {
		SortedList<String> list = new SortedList<String>();

		// Add some elements
		list.add("apple");
        list.add("banana");
        list.add("cantaloupe");
		// Clear the list
		list.clear();
		// Test that the list is empty
		assertEquals(0, list.size());
	}

	/**
	 * Test the functionality of the isEmpty method.
	 */
	@Test
	public void testIsEmpty() {
		SortedList<String> list = new SortedList<String>();
		
		// Test that the list starts empty
		assertTrue(list.isEmpty());
		// Add at least one element
		list.add("apple");
        list.add("banana");
        list.add("cantaloupe");
		// Check that the list is no longer empty
        assertFalse(list.isEmpty());
	}

	/**
	 * Test the contains method.
	 */
	@Test
	public void testContains() {
		SortedList<String> list = new SortedList<String>();
		
		// Test the empty list case
		assertFalse(list.contains("apple"));
		// Add some elements
		list.add("apple");
        list.add("banana");
        list.add("cantaloupe");
		// Test some true and false cases
        assertTrue(list.contains("banana"));
        assertTrue(list.contains("cantaloupe"));
        assertFalse(list.contains("pear"));
	}
	
	/**
	 * Test the functionality of the equals method.
	 */
	@Test
	public void testEquals() {
		SortedList<String> list1 = new SortedList<String>();
		SortedList<String> list2 = new SortedList<String>();
		SortedList<String> list3 = new SortedList<String>();
		
		// Make two lists the same and one list different
		list1.add("apple");
        list1.add("banana");
        list1.add("cantaloupe");
        
        list2.add("apple");
        list2.add("banana");
        list2.add("cantaloupe");
        
        list3.add("apple");
        list3.add("banana");
		
		// Test for equality and non-equality
        assertEquals(list1, list2);
        assertEquals(list1, list1);
        assertEquals(list2, list1);
        assertNotEquals(list1, list3);
        assertNotEquals(list2, list3);
	}
	
	/**
	 * Test the functionality of the hashCode method.
	 */
	@Test
	public void testHashCode() {
		SortedList<String> list1 = new SortedList<String>();
		SortedList<String> list2 = new SortedList<String>();
		SortedList<String> list3 = new SortedList<String>();
		
		// Make two lists the same and one list different
		list1.add("apple");
        list1.add("banana");
        list1.add("cantaloupe");
        
        list2.add("apple");
        list2.add("banana");
        list2.add("cantaloupe");
        
        list3.add("apple");
        list3.add("banana");
        
		// Test for the same and different hashCodes
        assertEquals(list1.hashCode(), list2.hashCode());
        assertEquals(list1.hashCode(), list1.hashCode());
        assertEquals(list2.hashCode(), list1.hashCode());
        assertNotEquals(list1.hashCode(), list3.hashCode());
        assertNotEquals(list2.hashCode(), list3.hashCode());
	}

}
 