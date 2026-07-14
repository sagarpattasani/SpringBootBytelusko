package com.sagar.learning;




import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

class ArrayTesting {
	
	
	
/*here we checking exception
 The reason is that your test is not checking whether the array is sorted.It is checking whether an 
 exception is thrown.
  
sortingArray() completes normally->
fail() is executed and The test fails.

If a NullPointerException occurs:->

Control jumps to the catch block,fail() is never executed and The test passes.
 */
	
	

	@Test
	void testSortingArray_Exception() {
		
		
		
		try {
			SortingArray array= new SortingArray();
			int unsorted[]= {2,5,3};
			int sortedArray[]=array.sortingArray(unsorted);
			for(int ele:sortedArray) {
				System.out.println(ele);
				
				
			}
			System.out.println("statement below exception");
			fail();
		}
		catch(NullPointerException e) {
			System.out.println("exceptin generated");
			
		}
		
		
		
		
		
	}
	
	

	@Test
	void testSortingArray_Exception2() {
		
		
		SortingArray array= new SortingArray();
		
		

		int unsorted[]= {2,5,3};
		assertThrows(NullPointerException.class, ()->array.sortingArray(unsorted));
		
		
	}
	

}
