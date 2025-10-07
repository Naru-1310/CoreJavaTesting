package com.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FramesAssignment {

	public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
   ChromeDriver driver=new ChromeDriver();
   driver.get("https://ui.vision/demo/webtest/dragdrop/");
   driver.manage().window().maximize();
   
   WebElement middleframe=driver.findElement(By.className("mdl-js"));
   driver.switchTo().defaultContent();
  
   WebElement drop=driver.findElement(By.id("bin"));
   System.out.println(drop.getText());
   
   WebElement drag=driver.findElement(By.id("one"));
   System.out.println(drag.getText());
   
   
   WebElement drag2=driver.findElement(By.id("two"));
   System.out.println(drag2.getText());

   
   WebElement drag3=driver.findElement(By.id("three"));
   System.out.println(drag3.getText());
 
   
   WebElement drag4=driver.findElement(By.id("four"));
   System.out.println(drag4.getText());
   
   WebElement drag5=driver.findElement(By.id("five"));
   System.out.println(drag5.getText());
   
   Actions action=new Actions(driver);
   action.dragAndDrop(drag, drop).build().perform();
   
   Actions action1=new Actions(driver);
   action1.dragAndDrop(drag2, drop).build().perform();
   
   
   Actions action3=new Actions(driver);
   action3.dragAndDrop(drag3, drop).build().perform();
   
   Actions action4=new Actions(driver);
   action4.dragAndDrop(drag4, drop).build().perform();
   
   Actions action5=new Actions(driver);
   action5.dragAndDrop(drag5, drop).build().perform();
   
	}

}
