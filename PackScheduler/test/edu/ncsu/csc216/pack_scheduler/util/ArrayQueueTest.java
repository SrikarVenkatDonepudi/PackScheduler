package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

/**
 * Test class for the ArrayQueue class
 */
public class ArrayQueueTest {

	@Test
	void testAddingAndRemoving() {
		ArrayQueue<Integer> queue = new ArrayQueue<Integer>(5);
		assertTrue(queue.isEmpty());
		
		//Test add/remove one element
		queue.enqueue(5);
		assertEquals(1, queue.size());
		assertEquals(5, queue.dequeue());
		assertEquals(0, queue.size());
		
		//Test removing an empty list
		try {
			queue.dequeue();
			fail("Cannot dequeue and empty list");
		} catch (NoSuchElementException e) {
			assertEquals("", e.getMessage());
		}
		
		//Test add/remove multiple elements interleaved
		queue.enqueue(5);
		queue.enqueue(3);
		queue.enqueue(10);
		queue.enqueue(6);
		queue.enqueue(0);
		assertEquals(5, queue.size());
		
		assertEquals(5, queue.dequeue());
		assertEquals(4, queue.size());
		
		assertEquals(3, queue.dequeue());
		assertEquals(3, queue.size());
		
		assertEquals(10, queue.dequeue());
		assertEquals(2, queue.size());
		
		queue.enqueue(24);
		assertEquals(3, queue.size());
		
		assertEquals(6, queue.dequeue());
		assertEquals(2, queue.size());
		
		queue.enqueue(74);
		assertEquals(3, queue.size());
		queue.enqueue(30);
		assertEquals(4, queue.size());
		
		assertEquals(0, queue.dequeue());
		assertEquals(3, queue.size());
		
		//Test adding an element that already exists in list
		try {
			queue.enqueue(74);
			fail("Should not add an element that is already in list");
		} catch (IllegalArgumentException e) {
			assertEquals(null, e.getMessage());
		}
	}
	
	@Test
	void testChangingCapacityBounds() {
		ArrayQueue<Integer> queue = new ArrayQueue<Integer>(5);
		
		//Test adding elements past capacity
		queue.enqueue(5);
		queue.enqueue(3);
		queue.enqueue(10);
		queue.enqueue(6);
		queue.enqueue(0);
		try {
			queue.enqueue(14);
			fail("Should not add past capacity");
		} catch (IllegalArgumentException e) {
			assertEquals(null, e.getMessage());
		}
		
		//Test increasing list capacity
		queue.setCapacity(6);
		queue.enqueue(20);
		assertEquals(6, queue.size());
	}
	
}
