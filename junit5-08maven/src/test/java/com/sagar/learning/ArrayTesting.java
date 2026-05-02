package com.sagar.learning;


import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;


import java.util.Arrays;

import org.junit.jupiter.api.Test;

class ArrayTesting {

	@Test
	void testArray() {
		int expected[]= {2,4,6,8};
		int actaul[]= {4,6,8,2};
		Arrays.sort(actaul);
		
	
		assertArrayEquals(expected, actaul);
		

	}

	@Test
	void testArray2() {
		int expected[]= {2,4,6,8};
		int actaul[]= {4,6,8,2};
		Arrays.sort(actaul);
		
		assertEquals(expected, actaul);// it compare the addres of expected and acutal assry so we use always the assertArrayEquals

		

	}


}
