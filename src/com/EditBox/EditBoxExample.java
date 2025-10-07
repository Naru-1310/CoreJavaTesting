package com.EditBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBoxExample {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("Livetech@gmail.com");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("Fullstac@123");
		
		
		 String user=username.getAttribute("value");
		 System.out.println("Username-->"+user);
		 
		 String pass=password.getAttribute("value");
		 System.out.println("Password-->"+pass);
		 
		 WebElement forgot=driver.findElement(By.linkText("Forgotten password?"));
	     // text.click();
		 
		 String text=forgot.getText();
		 System.out.println("LInk-->"+text);
		 
		 String user1=username.getAttribute("id");
		 System.out.println(user1);
		 
		 String pass1=password.getAttribute("class");
		 System.out.println(pass1);
		 
		 String f11=forgot.getAttribute("href");
		 System.out.println(f11);
		 
	}

}
