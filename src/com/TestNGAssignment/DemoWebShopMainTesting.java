package com.TestNGAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class DemoWebShopMainTesting extends DemoWebShopBaseTest{

	
	@Test
	public void DWSTesting()
	{
		
		WebElement userName=driver.findElement(By.name("Email"));
		userName.sendKeys("ghybl@gmail.com");
		
		WebElement password=driver.findElement(By.id("Password"));
		password.sendKeys("Ram@12345");
		
		WebElement login=driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input"));
		login.click();
		
		WebElement logout=driver.findElement(By.linkText("Log out"));
		logout.click();
	}
}
