package com.CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
	      ChromeDriver driver=new ChromeDriver();
	      driver.get("https://www.facebook.com/login/");
	      driver.manage().window().maximize();
	      
	      //tagname#idvalue
	
	       WebElement user=driver.findElement(By.cssSelector("input#email"));
	       user.sendKeys("LiveTch");
	
	       //Tagname.Classname
	       WebElement pass=driver.findElement(By.cssSelector("input.inputtext "));
	       pass.sendKeys("LiveTech@gmail.com");
	       
	       //Tagname[attribute='value']
	      WebElement password=driver.findElement(By.cssSelector("input[placeholder='Password']"));
	      password.sendKeys("Ram@123");
	      
	      //Tagname.class[attribute='value,]
	      
	      WebElement login=driver.findElement(By.cssSelector("button._42ft[name='login']"));
	      login.click();
	      
	}

}
