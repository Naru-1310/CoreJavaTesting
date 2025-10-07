package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAssertions {

	
	int Expected=5;
	int Actual=6;
	@Test
	public void assertionTest()
	{
		
		//Assert.assertEquals(Expected, Actual,"Both are equal");
		//Assert.assertNotEquals(Expected,Actual,"Both Are Noe Equal");
		//Assert.assertTrue(Actual>2, "True");
		//Assert.assertTrue(Actual<2, "False");
		//Assert.assertNull(Actual, "object is null");
		Assert.assertNotNull(Actual, "object is not null");
		
	}
}
