package com.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBoxAssignment {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		//getAttribute();
		WebElement user=driver.findElement(By.id("username"));
		user.sendKeys("testingtool@gmail.com");
		
		WebElement pass=driver.findElement(By.id("password"));
		pass.sendKeys("Automation@123");
		
		//getText();
		WebElement forgot=driver.findElement(By.linkText("Forgot Your Password?"));
		
		WebElement domain=driver.findElement(By.linkText("Use Custom Domain"));
		
		WebElement grid=driver.findElement(By.id("gidr-email-log-in-button"));
		
		//getAttribute();
		String user1=user.getAttribute("value");
		System.out.println("Username is a:"+user1);
		
		String pass1=pass.getAttribute("value");
		System.out.println("Password is a:"+pass1);
		
		//getText();
		String text=forgot.getText();
		System.out.println(text);
		
		String use=domain.getText();
		System.out.println(use);
		
         String log=grid.getAttribute("href");
         System.out.println(log);
	}

}
