package com.Alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
   ChromeDriver driver=new ChromeDriver();
   driver.get("https://omayo.blogspot.com/");
   driver.manage().window().maximize();
   
   WebElement alert=driver.findElement(By.id("alert1"));
   alert.click();
   //Syntax:
   Alert alertText=driver.switchTo().alert();
   
   //1. accept():
   alertText.accept();
   //2.dismiss():
   alertText.dismiss();
   //3.getText()
   System.out.println(alertText.getText());
   //4.sendKeys:
   alertText.sendKeys("LiveTech");
   
	}

}
