package in.sagar.learning;

import static org.junit.Assert.*;

import org.junit.Test;

public class ReverseStringTest {

//	@Test
//	public void test() {
//ReverseString reverse= new ReverseString();
// String actual = reverse.revereseString("java");
// String excpected="avaj";
// assertEquals(excpected, actual);
//	}
	
	
	@Test
	public void test() {
ReverseString reverse= new ReverseString();
 assertEquals("avaj", reverse.revereseString("java"));
	}

}
