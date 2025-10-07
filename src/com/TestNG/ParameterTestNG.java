package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterTestNG {

	
	@Test
	@Parameters({"username","password"})
	public void loginTest(String user,String pass)
	{
		System.out.println("Username"+user);
		System.out.println("password"+pass);
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement userName=driver.findElement(By.name("username"));
		userName.sendKeys(user);
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys(pass);
		
		driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
	}
	
	
	
	
	
}
