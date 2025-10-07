package com.TestNGAssignment;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class InstagramBaseTest {

	public static WebDriver driver;
	String applicationURL="https://www.instagram.com/";
	
	@BeforeMethod
	public void applicationLunch()
	{
		driver=new ChromeDriver();
		driver.get(applicationURL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}
	@AfterMethod
	public void applicationClose()
	{
		
	}
}
