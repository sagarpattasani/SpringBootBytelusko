package com.sagar.learning;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TestTrial {

	@Test
	void test() {
		assertEquals(9,3*3);
	}
	@Test
	void testcomputeSquareArea() {
		
		Shapes shapes= new Shapes();
		
		assertEquals(576, shapes.comuteSqure(24));
		
		
	}
	@Test
	 void testComputeCirceArea() {
		 Shapes shapes= new Shapes();
		 
		 assertEquals(76.5, shapes.ComputeCirceArea(5), "area of circle caluculation is wrong");
	 }
	
	@Test
	 void testComputeCirceArea_supplier() {
		 Shapes shapes= new Shapes();
		 
		 assertEquals(78.5, shapes.ComputeCirceArea(5),()-> "area of circle caluculation is wrong");
	 }

}
