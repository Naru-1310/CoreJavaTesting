package com.DoubleClick;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");	
	     ChromeDriver driver=new ChromeDriver();
	     driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
			driver.manage().window().maximize();
			
			driver.switchTo().frame("iframeResult");
			WebElement field1=driver.findElement(By.id("field1"));
			field1.clear();
			field1.sendKeys("LiveTech");
			
			WebElement field2=driver.findElement(By.id("field2"));
			field2.sendKeys("FullStack");
			
			WebElement copyText=driver.findElement(By.xpath("//button[text()='Copy Text']"));
			Actions action=new Actions(driver);
			action.moveToElement(copyText).doubleClick().build().perform();
			//
			WebElement copyText1=driver.findElement(By.xpath("/html/body/p"));
			String title=copyText1.getText();
			System.out.println(title);
	}

}
