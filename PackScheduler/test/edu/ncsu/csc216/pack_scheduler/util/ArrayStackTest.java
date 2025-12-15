package edu.ncsu.csc216.pack_scheduler.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This class tests the ArrayStack Class and its methods
 * @author Peter Holt
 */
class ArrayStackTest {

	/**
	* This tests adding and removing elements from the stack
	*/
	@Test
	void arrayListTest() {
		ArrayStack<Integer> stack = new ArrayStack<Integer>(5);
		
		stack.push(1);
		stack.push(2);
		stack.push(3);
		stack.push(4);
		stack.push(5);
		
		assertEquals(5, stack.size());
		
		assertEquals(5, stack.pop());
		assertEquals(4, stack.pop());
		assertEquals(3, stack.pop());
		assertEquals(2, stack.pop());
		assertEquals(1, stack.pop());
		
		assertTrue(stack.isEmpty());
		
		stack.setCapacity(5);
		
		
		
	}

}
