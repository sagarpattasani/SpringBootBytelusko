package com.sagar.learning;
import static org.junit.jupiter.api.Assertions.assertTimeout;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ArrayTesting {
	
	
	
	ArrayTesting(){
		
		System.out.println("test obj created before test method ");
		
	}
	
	@BeforeAll
	void beforeAll() {
		System.out.println("before all test");
		
	}
	
	@AfterAll 
	void afterAll() {
		System.out.println("AfterAll all test");
		
	}
	@BeforeEach
	void init() {
		
		System.out.println("before test");
	}

	@Test
	void testSortingMethod_Perfomance() {
		
	SortingArray array= new SortingArray();
	int unsorted[]= {2,5,1};
	assertTimeout(Duration.ofMillis(100), ()-> array.sortingArray(unsorted));
	
	System.out.println("actual test running");
	}
	
	@Test
	void testSortingMethod_Perfomance2() {
		
	SortingArray array= new SortingArray();
	int unsorted[]= {2,5,1};
	assertTimeout(Duration.ofMillis(1000), ()-> array.sortingArray(unsorted));
	
	System.out.println("actual test running");
	}
	
	@AfterEach
	void destroy() {
		
		System.out.println("after all test clean up");
		
		
	}
	

}
