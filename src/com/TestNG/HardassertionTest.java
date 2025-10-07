package com.TestNG;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardassertionTest {

	
	@Test
	public void hardAssertion()
	{
		System.out.println("Hard assertion is successfull");
		Assert.assertEquals("A", "A");
		System.out.println("Hard assertion is successfull");
	}
	
	
	
	
}
