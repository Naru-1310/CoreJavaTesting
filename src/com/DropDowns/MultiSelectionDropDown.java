package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectionDropDown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().window().maximize();
		
		WebElement ide=driver.findElement(By.id("ide"));
		
		Select ideName=new Select(ide);
		
		List<WebElement>ideNameOptions=ideName.getOptions();
//		int courseNameCount=courseNameOptions.size();
//		System.out.println(courseNameCount);
		System.out.println(ideNameOptions.size());
		
		for(int i=0;i<ideNameOptions.size();i++)
		{
			System.out.println(ideNameOptions.get(i).getText());
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(WebElement count:ideNameOptions)
		{
			System.out.println(count.getText());
		}
		Thread.sleep(3000);
		ideName.selectByIndex(0);
		Thread.sleep(3000);
		ideName.selectByVisibleText("IntelliJ IDEA");
		Thread.sleep(3000);
		ideName.selectByValue("vs");
		
		
		WebElement options=ideName.getFirstSelectedOption();
		System.out.println("The Last Selected option is:"+options.getText());
		
		List<WebElement>allOptions=ideName.getAllSelectedOptions();
		
		for(WebElement option1:allOptions)
		{
			System.out.println("All Selected option:"+option1.getText());
		}
		Thread.sleep(3000);
		//ideName.deselectAll();
		
		//ideName.deselectedByIndex(3);
		
		//ideName.deselectByValue("vs");
		
		ideName.deselectByVisibleText("IntelliJ IDEA");
	}

}
