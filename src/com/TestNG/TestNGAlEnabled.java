package com.TestNG;

import org.testng.annotations.Test;

public class TestNGAlEnabled {

@Test(enabled=false)
   public void addEmploye()
{
	System.out.println("Add Employe");
}
@Test	
   public void selectEmploye()
{
	System.out.println("Select Employe");
}
@Test(enabled=false)
    public void deleteEmploye()
{
	System.out.println("Delete Employe");
}
@Test
    public void updateEmploye()
{
	System.out.println("Update Employe");
}
@Test(enabled=false)
	public void retriuveEmpoye()
	{
		System.out.println("Retrieve Employe");
	}
	
	
	
	
	
	
}
