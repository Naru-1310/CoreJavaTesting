package com.ContextClick;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContextClickExample {

	public static void main(String[] args) throws InterruptedException {
		
	System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");	
     ChromeDriver driver=new ChromeDriver();
     driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		
		//xpath s: //tagname[text()='value']
		
		WebElement rightClick=driver.findElement(By.xpath("//span[text()='right click me']"));
		Actions action=new Actions(driver);
		action.moveToElement(rightClick).contextClick().build().perform();
		
		WebElement copy=driver.findElement(By.xpath("//span[text()='Copy']"));
		copy.click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		
		
		
		
		
	}

}
