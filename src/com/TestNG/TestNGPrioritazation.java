package com.TestNG;

import org.testng.annotations.Test;

public class TestNGPrioritazation {

@Test(priority=1)
   public void addEmploye()
{
	System.out.println("Add Employe");
}
@Test(priority=2)	
   public void selectEmploye()
{
	System.out.println("Select Employe");
}
@Test(priority=3)
    public void deleteEmploye()
{
	System.out.println("Delete Employe");
}
@Test(priority=4)
    public void updateEmploye()
{
	System.out.println("Update Employe");
}
@Test(priority=5)
	public void retriuveEmpoye()
	{
		System.out.println("Retrieve Employe");
	}
	
	
	
	
	
	
}
