package com.TestNGAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class InstagramMainTesting extends  InstagramBaseTest {
    
	
	@Test
	public void instsgramTesting()
	{
	  WebElement userName=driver.findElement(By.name("username"));	
	  userName.sendKeys("LiveTech");
	  
	  WebElement password=driver.findElement(By.name("password"));	
	  password.sendKeys("Live@123");
	  
	  WebElement login=driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div/section/main/article/div[2]/div[1]/div[2]/div/form/div[1]/div[3]"));	
	  login.click();
	}
	
}
