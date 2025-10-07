package com.VisibilityOfAnWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityWebElementExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
	    ChromeDriver driver=new ChromeDriver();
	    driver.get("https://login.salesforce.com/?locale=in");
	     driver.manage().window().maximize();
	     
	     //1. isDisplayed ():
	    WebElement displyed=driver.findElement(By.id("username"));
	    boolean disply=displyed.isDisplayed();
	     System.out.println(disply);
	     displyed.sendKeys("LiveTech");
	     
	     //2. isEnabled ()
	     WebElement enabled=driver.findElement(By.id("password"));
	      boolean enable=enabled.isEnabled();
	      System.out.println(enable);
	      enabled.sendKeys("Selenium");
	      
	      //3. isSelected ():
	      WebElement selected=driver.findElement(By.id("rememberUn"));
	      boolean select=selected.isSelected();
	      System.out.println(select);
	      Thread.sleep(3000);
	      selected.click();
	      boolean select1=selected.isSelected();
	      System.out.println(select1);
	      
	      driver.close();
	}

}
