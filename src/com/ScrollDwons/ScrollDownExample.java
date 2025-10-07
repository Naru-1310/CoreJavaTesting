package com.ScrollDwons;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDownExample {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		  driver.get("https://the-internet.herokuapp.com/");	
		  driver.manage().window().maximize();
		  
		  JavascriptExecutor js=(JavascriptExecutor)driver;
        //Scenario 1: To scroll down the web page by pixel.
//		js.executeScript("window.scrollBy(0,200", ""); 
//		js.executeScript("window.scrollBy(0,-200", "");
		
		//Scenario 2: To scroll down the web page by the visibility of the element.
		
//		  WebElement contextproperty=driver.findElement(By.linkText("Context Menu"));
//		  js.executeScript("arguments[0].scrollIntoView();", contextproperty);
	
//		  WebElement entryproperty=driver.findElement(By.linkText("Entry Ad"));
//		  js.executeScript("arguments[0].scrollIntoView();", entryproperty);
	
//	Scenario 3: To scroll down the web page at the bottom of the page.
		//js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		  js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	
	}
}
