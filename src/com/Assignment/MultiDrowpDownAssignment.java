package com.Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiDrowpDownAssignment {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ironspider.ca/forms/dropdowns.htm");
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,2500)","");
		
		WebElement coffeeproperty=driver.findElement(By.name("coffee2"));
		
		Select coffeename=new  Select(coffeeproperty);
		List<WebElement>Coffee=coffeename.getOptions();
		System.out.println(Coffee.size());
		
		for(int i=0;i<Coffee.size();i++)
		{
			System.out.println(Coffee.get(i).getText());
			System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@");
			for(WebElement count:Coffee)
			{
             System.out.println(count.getText());
			}
			coffeename.selectByIndex(3);
			Thread.sleep(2000);
			coffeename.selectByValue("sugar");
			Thread.sleep(2000);
			coffeename.selectByVisibleText("With cream & sugar");
			Thread.sleep(2000);
			coffeename.selectByValue("honey");
			coffeename.selectByIndex(8);
		}
	}

}
