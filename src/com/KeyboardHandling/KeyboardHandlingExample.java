package com.KeyboardHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardHandlingExample {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,400)", "");
		
		WebElement username=driver.findElement(By.id("userName"));
		username.sendKeys("liveTech");
		
		WebElement emailname=driver.findElement(By.id("userEmail"));
		emailname.sendKeys("livetech@gmail.com");
		
		WebElement adress=driver.findElement(By.id("currentAddress"));
		adress.sendKeys("AmerpethHydrabad");
		
		Actions action=new Actions(driver);
//		action.keyDown(Keys.CONTROL);
//		action.sendKeys("a");
//		action.keyDown(Keys.CONTROL);
//		action.perform();
		
		action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		WebElement permanantAddress=driver.findElement(By.id("permanentAddress"));
		action.sendKeys(Keys.TAB);
		action.perform();
		action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	}

}
