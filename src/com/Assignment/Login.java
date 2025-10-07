package com.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) {
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
		 ChromeDriver driver=new ChromeDriver();
		 driver.get("http://127.0.0.1:5050/ejagruti/tariefdeal/ui/login");
		 driver.manage().window().maximize();
		 
		 WebElement user=driver.findElement(By.id("username"));
		 user.sendKeys("ejagruti");
		 
		 WebElement pass=driver.findElement(By.id("password"));
		pass.sendKeys("Admin@12");
		
		WebElement login=driver.findElement(By.cssSelector(".form-container > button:nth-child(3)"));
	    login.click();
	    
	    String username=user.getAttribute("value");
	    System.out.println("UserName is A:-"+username);
	    
	    String password=pass.getAttribute("value");
	    System.out.println("Password is A:-"+password);
	    
	    String Expected="Invalid Username or password.\nPlease try again!!!";
	    System.out.println("Expected:-"+Expected);
	    
	    WebElement title=driver.findElement(By.id("tokenDisplay"));
	    String Actual=title.getText();
	    System.out.println("Actual v:-"+Actual);
	    
	    if(Actual.contains(Expected))
	    {
	    	System.out.println("Test case Pass");
	    }
	    else
	    {
	    	System.out.println("Test Case fail");
	    }
	    if(Expected.equals(Actual))
	    {
	    	System.out.println("Test Macth");
	    }
	    else
	    {
	    	System.out.println("Test notmacth ");
	    }
	    if(Expected.equalsIgnoreCase(Actual))
	    {
	    	System.out.println("Yes");
	    }
	    else
	    {
	    	System.out.println("No");
	    }
	}

}
