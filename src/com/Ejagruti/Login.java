package com.Ejagruti;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
  public static void main(String[] args) {
	System.setProperty("webdriver,chrome driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
	 ChromeDriver driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("http://127.0.0.1:5050/ejagruti/tariefdeal/ui/task1");
	 
//	 WebElement userName=driver.findElement(By.id("username"));
//	 userName.sendKeys("ejagruti");
//	 WebElement password=driver.findElement(By.id("password"));
//	 password.sendKeys("Admin@123");
//	 
//	 WebElement login=driver.findElement(By.tagName("button"));
//	 login.click();
//	 
//	WebElement task=driver.findElement(By.className("menu-text"));
//	task.click();
	 
	 
	WebElement ejagruti= driver.findElement(By.id("ej1"));
	ejagruti.sendKeys("Ejagruti");
	
	WebElement obj=driver.findElement(By.name("ejagruti"));
	obj.sendKeys("Motiram");
	
	WebElement obj2=driver.findElement(By.className("textarea"));
	obj2.sendKeys("Ram");
 }
}
