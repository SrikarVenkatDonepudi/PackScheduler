package edu.ncsu.csc216.pack_scheduler.util;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
/**
 * Tests the ArrayList Class with a list of Strings as
 * instructed in the lab because it is easier.
 * @author Ian Patrick
 */
public class LinkedAbstractListTest {

	/** private word array for testing */
	private String[] words = {"bird 1", "bird 2", "bird 3", "bird is the word", "lol", 
			"the bbbbbbbb", "7", "8", "9", "Dex", "More", "Yes lawd"}; 
	
	/**
	 * This Tests the ArrayList Constructor
	 */
	@Test
	public void testLinkedAbstractList() {
		LinkedAbstractList<String> al = new LinkedAbstractList<String>(250);
		assertEquals(0, al.size());
		
		// test basic adding and removing
		al.add(words[0]);
		assertEquals(words[0], al.get(0));
		assertEquals(1, al.size());
		assertEquals(words[0], al.remove(0));
		assertEquals(0, al.size());
		
		// test expanding the capacity (using default add)
		for (String s : words) al.add(s);
		assertEquals(12, al.size());
		
		// test adding in the middle
		al.add(5, words[0] + "1");
		assertEquals(13, al.size());
		assertEquals(words[0] + "1", al.get(5));
		
		// test remove in the middle
		assertEquals(words[0] + "1", al.remove(5));
		assertEquals(12, al.size());
		assertEquals(words[5], al.get(5));
		assertEquals(words[1], al.remove(1));
		al.add(1, words[1]);
		
		//  test set
		assertEquals(words[1], al.set(1, words[1] + "1"));
		assertEquals(words[1] + "1", al.get(1));
        assertEquals(12, al.size());
		
		// test index out of bounds
		assertThrows(IndexOutOfBoundsException.class, () -> al.add(13, words[3] + "1"));
		assertThrows(IndexOutOfBoundsException.class, () -> al.set(12, words[3] + "1"));
		assertThrows(IndexOutOfBoundsException.class, () -> al.get(12));
		assertThrows(IndexOutOfBoundsException.class, () -> al.remove(12));
		
		// test null add
		assertThrows(NullPointerException.class, () -> al.add(0, null));
		
		// test add duplicate
		assertThrows(IllegalArgumentException.class, () -> al.add(words[0]));
		
		// test set duplicate
		assertThrows(IllegalArgumentException.class, () -> al.set(1, words[0]));
	}
}
