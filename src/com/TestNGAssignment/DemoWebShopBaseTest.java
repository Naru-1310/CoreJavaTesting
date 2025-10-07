package com.TestNGAssignment;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class DemoWebShopBaseTest {
  
	public static WebDriver driver;
	String DWSURL="https://demowebshop.tricentis.com/login";
	
	  @BeforeMethod
	  public void applicationLunch()
	  {
		  driver=new ChromeDriver();
		  driver.get(DWSURL);
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	  }  
	  
	  @AfterMethod
	public void applicationClose()
	{
		//driver.close();
	}
	  
}
