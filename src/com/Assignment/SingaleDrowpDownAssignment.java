package com.Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingaleDrowpDownAssignment {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://omayo.blogspot.com/");
        driver.manage().window().maximize();
        
        WebElement news=driver.findElement(By.id("drop1"));
        
         Select courseName=new Select(news);
		
		List<WebElement>courseNameOptions=courseName.getOptions();
//		int courseNameCount=courseNameOptions.size();
//		System.out.println(courseNameCount);
		System.out.println(courseNameOptions.size());
		
		for(int i=0;i<courseNameOptions.size();i++)
		{
			System.out.println(courseNameOptions.get(i).getText());
			
		}
		System.out.println("@@@@@@@@@@@@@@");
		for(WebElement count:courseNameOptions)
		{
			System.out.println(count.getText());
		}
		Thread.sleep(3000);
		courseName.selectByIndex(3);
		Thread.sleep(3000);
		courseName.selectByValue("mno");
		Thread.sleep(3000);
		courseName.deselectByVisibleText("doc 2");
		
		WebElement option=courseName.getFirstSelectedOption();
		System.out.println("The  Last Selected option:"+option);
	}

}
