package i.sagar.learning;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import in.sagar.learning.ReverseString;

class ReverseStringTest {

	@Test
	void test() {
		ReverseString reverse= new ReverseString();
		 assertEquals("avaj", reverse.revereseString("java"));
		 assertEquals("sagar", reverse.revereseString("ragas"));
	}

}
