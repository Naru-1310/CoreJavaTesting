package com.MouseHoverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverExample {

	public static void main(String[] args) {
		
	System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");	
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://spiceclub.spicejet.com/signup/signup");
	driver.manage().window().maximize();
		
		WebElement spice=driver.findElement(By.id("pointDropdown"));
		Actions jet=new Actions(driver);
		jet.moveToElement(spice).build().perform();
	}

}
