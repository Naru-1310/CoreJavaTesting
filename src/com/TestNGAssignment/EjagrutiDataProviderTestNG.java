package com.TestNGAssignment;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class EjagrutiDataProviderTestNG {

	@DataProvider(name="logindata")
	public Object[][]getdata(){
	return new Object[][] {
		{"admin","narayan"},
		{"ejagruti","admin12"},
		{"admin123","ejagruti"},
		{"ejagruti","Admin@123"}
	};
	}
	@Test(dataProvider="logindata")
	public void logintest(String username,String password)
	{
	System.out.println("Username"+username+" "+password);
		
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://127.0.0.1:5050/ejagruti/tariefdeal/ui/login");
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	
	WebElement userName=driver.findElement(By.id("username"));
	userName.sendKeys( username);
	WebElement Password=driver.findElement(By.id("password"));
	Password.sendKeys(password);
	
	driver.findElement(By.xpath("/html/body/div[1]/button")).click();
	

	}
	
	
	
	}


