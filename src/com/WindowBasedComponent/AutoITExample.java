package com.WindowBasedComponent;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class AutoITExample {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
         driver.manage().timeouts().pageLoadTimeout(10,TimeUnit.SECONDS);
	
         WebElement userName=driver.findElement(By.name("username"));
 		userName.sendKeys("Admin");
 		
 		WebElement password=driver.findElement(By.name("password"));
 		password.sendKeys("admin123");
 		
 		WebElement loginClick=driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
 	    loginClick.click();
 	    
 	    driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a")).click();
 	    
 	   driver.findElement(By.linkText("Add Employee")).click();
 	   
 	   
 	   WebElement firstname=driver.findElement(By.name("firstName"));
 	   firstname.sendKeys("Loard");

 	   WebElement lastname=driver.findElement(By.name("lastName"));
 	   lastname.sendKeys("Balaji");
		
 	   WebElement photo=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[1]/div/div[2]/div/button"));
	  // photo.click();
	   JavascriptExecutor js=(JavascriptExecutor)driver;
	   js.executeScript("arguments[0].click();", photo);
	}

}
