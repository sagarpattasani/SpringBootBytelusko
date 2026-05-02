package in.sp.sagar;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ShapesTest {
	
	Shapes shapes= new Shapes();
	

	@Test
	void testcomuteSqureArea() {
		assertEquals(576, shapes.comuteSqure(24));

	}


	@Test
	void testComputeCirceArea() {
		assertEquals(78.5, shapes.ComputeCirceArea(5),"LOGIC IS WRONG");

	}

}
