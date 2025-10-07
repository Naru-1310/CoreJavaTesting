package com.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidLogin {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
		 ChromeDriver driver=new ChromeDriver();
		 driver.get("http://127.0.0.1:5050/ejagruti/tariefdeal/ui/login");
		 driver.manage().window().maximize();
		 
		WebElement user1=driver.findElement(By.id("username"));
		user1.sendKeys("ejagruti");
		
		WebElement pass1=driver.findElement(By.id("password"));
		pass1.sendKeys("Admin@123");
		
		String username1=user1.getAttribute("value"); 
		 System.out.println("User Name Is:-"+username1);
		  
		   String Password1=pass1.getAttribute("value"); 
		  System.out.println("Password Is:-"+Password1);
		 	    
		WebElement login=driver.findElement(By.cssSelector(".form-container > button:nth-child(3)"));
	    login.click();	    
	    
	      String Expected="Welcome to eJagruti!!!";
	      System.out.println("Expected Result:-"+Expected);
	      
	      WebElement title=driver.findElement(By.xpath("/html/body/p"));
	      String Actual=title.getText();
	      System.out.println("Atual Result:-"+Actual);
	      if(Expected.equals(Actual))
	      {
	    	  System.out.println("Test Case Pass");
	      }
	      else
	      {
	    	  System.out.println("Test Case Fail");
	      }
	}

}
