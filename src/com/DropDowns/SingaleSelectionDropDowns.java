package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingaleSelectionDropDowns {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().window().maximize();
		
		WebElement course=driver.findElement(By.id("course"));
		
		Select courseName=new Select(course);
		
		List<WebElement>courseNameOptions=courseName.getOptions();
//		int courseNameCount=courseNameOptions.size();
//		System.out.println(courseNameCount);
		System.out.println(courseNameOptions.size());
		
		for(int i=0;i<courseNameOptions.size();i++)
		{
			System.out.println(courseNameOptions.get(i).getText());
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(WebElement count:courseNameOptions)
		{
			System.out.println(count.getText());
		}
		Thread.sleep(3000);
		courseName.selectByIndex(4);
		Thread.sleep(3000);
		courseName.selectByValue("net");
		Thread.sleep(3000);
		courseName.deselectByVisibleText("java");
		
		WebElement options=courseName.getFirstSelectedOption();
		System.out.println("The Last Selected option is:"+options);
		
		List<WebElement>allOptions=courseName.getAllSelectedOptions();
		
		for(WebElement option1:allOptions)
		{
			System.out.println(option1.getText());
		}
		
		//courseName.deselectAll();
		
		//courseName.deselectedByIndex(3);
	}

}
