package com.MultipleTabsAndWindows;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleTabsExample {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
	  driver.get("https://mail.google.com/mail/u/0/#inbox");	
	  driver.manage().window().maximize();
	
	  //Parentid
	  String parentid=driver.getWindowHandle();
	  System.out.println("Parent Window Id:-"+ parentid);
	  System.out.println(driver.getTitle());
	  //Childid
	 WebElement child=driver.findElement(By.linkText("Help"));
	  child.click();
	  
	  Set<String>childid=driver.getWindowHandles();
	  System.out.println("Childwindow id is:"+childid);
	  System.out.println(driver.getTitle());
	if(parentid.equals(childid))
	{
		System.out.println("True");
	}
	else
	{
		System.out.println("False");
	}
	if(childid.contains(parentid))
	{
		System.out.println("True");
	}
	else
	{
		System.out.println("false");
	}
	}

}
