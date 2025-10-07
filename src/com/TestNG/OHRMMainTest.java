package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class OHRMMainTest extends OHRMBaseTest {

	@Test
	public void OHRMTesting()
	{
		WebElement userName=driver.findElement(By.name("username"));
		userName.sendKeys("Admin");
		
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys("admin123");
		
		WebElement loginClick=driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
	    loginClick.click();
	    
	    WebElement cliclkUser=driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p"));
	    cliclkUser.click();
	    
	    WebElement logout=driver.findElement(By.linkText("Logout"));
	    logout.click();
	}
	
}
