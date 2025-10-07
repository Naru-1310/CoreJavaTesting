package com.MultipleTabsAndWindows;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabSwitchExample {

	public static void main(String[] args) {
	
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		
		//This is only Tab
	     driver.switchTo().newWindow(WindowType.TAB);
	     driver.get("https://www.facebook.com/");
	     System.out.println(driver.getTitle());
	     
	     driver.switchTo().newWindow(WindowType.TAB);
	     driver.get("https://www.amazon.in/");
	     System.out.println(driver.getTitle());
	     
	     //This is only Wiindow
	     
	     driver.switchTo().newWindow(WindowType.WINDOW);
	     driver.get("https://www.myntra.com/");
         System.out.println(driver.getTitle());
         
	     driver.switchTo().newWindow(WindowType.WINDOW);
	     driver.get("https://www.meesho.com/");
	     System.out.println(driver.getTitle());
	     
	     //driver.close();
	     driver.quit();
	}

}
