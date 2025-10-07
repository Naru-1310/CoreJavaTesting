package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class EjagrutiParameterTestNG {

	@Test
	@Parameters({"username","password"})
	public void login(String user,String pass)
	{
		System.out.println("Username-->"+user);
		System.out.println("Password-->"+pass);
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1:5050/ejagruti/tariefdeal/ui/login");
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
		WebElement userName=driver.findElement(By.id("username"));
		userName.sendKeys( user);
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys(pass);
		
		driver.findElement(By.xpath("/html/body/div[1]/button")).click();
		
		driver.findElement(By.linkText("Logout")).click();
	}
}
