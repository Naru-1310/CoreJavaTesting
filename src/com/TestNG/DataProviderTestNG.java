package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTestNG {

	
	
	
	
	@DataProvider(name="logindata")
	public Object[][]getdata(){
	return new Object[][] {
		{"Admin","Laddu"},	
		{"admin123","laddu"},	
		{"Laddu","Nani"},
		{"Admin","admin123"},
	};
		
	}
	@Test(dataProvider="logindata")
		public void loginTest(String username,String password)
		{
			System.out.println("username"+username+" "+password);
			
			ChromeDriver driver=new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			
			WebElement userName=driver.findElement(By.name("username"));
			userName.sendKeys(username);
			WebElement Password=driver.findElement(By.name("password"));
			Password.sendKeys(password);
			
			driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
		}
		
		
		
	}

