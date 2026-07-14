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
/*
  By default per method JUnit creates a new object for every test method.

if we use @TestInstance(TestInstance.Lifecycle.PER_CLASS) is a JUnit 5 annotation that tells JUnit to
 create only one instance of the test class and use it for all test methods.

 */




/*
  Annotation    Runs                             Purpose                                                           |
| ------------| ----------------------------- | ----------------------------------------------------------------- |
| @BeforeAll  | Once before all test methods   | One-time setup (e.g., database connection, loading configuration) |
| @AfterAll   | Once after all test methods    | One-time cleanup (e.g., close database connection)                |
| @BeforeEach | Before every test method       | Prepare test data or initialize objects                           |
| @AfterEach  | After every test method        | Clean up after each test                                          |

 */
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
