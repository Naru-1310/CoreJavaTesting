package com.TestNGAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class SaleforceMainTesting extends SalesforceBaseTest{

	@Test
	public void instsgramTesting()
	{
	  WebElement userName=driver.findElement(By.id("username"));	
	  userName.sendKeys("LiveTech");
	  
	  WebElement password=driver.findElement(By.id("password"));	
	  password.sendKeys("Live@123");
	  
	  WebElement login=driver.findElement(By.id("Login"));	
	  login.click();
	}
	
	
}
