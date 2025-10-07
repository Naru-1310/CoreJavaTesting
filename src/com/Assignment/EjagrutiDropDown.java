package com.Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class EjagrutiDropDown {

	public static void main(String[] args) throws InterruptedException {

    ChromeDriver driver=new ChromeDriver();
     driver.get("http://127.0.0.1:5050/ejagruti/tariefdeal/ui/task1");
     driver.manage().window().maximize();
//     WebElement course=driver.findElement(By.name("language"));
//     Select courseName=new Select(course);
//     List<WebElement>courseNameOptions=courseName.getOptions();
//     // int options=courseNameOptions.size();
//     // System.out.println(options);
//     System.out.println(courseNameOptions.size());
         JavascriptExecutor js=(JavascriptExecutor)driver;
     js.executeScript("window.scrollBy(0,500)","");
//     
//     for(int i=0;i<courseNameOptions.size();i++)
//     {
//     System.out.println(courseNameOptions.get(i).getText());
//     }
//     System.out.println("@@@@@@@@@@@@@@@@@@@@@");
//     for(WebElement options:courseNameOptions)
//     {
//     System.out.println(options.getText());
//     }
//     courseName.selectByIndex(11);
//     Thread.sleep(3000);
//     courseName.selectByVisibleText("Dutch");
     
     WebElement firstvalue=driver.findElement(By.id("ej2"));
     firstvalue.sendKeys("200");
     Actions action=new Actions(driver);
     action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
     action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
     
     WebElement firstvalue1=driver.findElement(By.id("ej3"));
     action.sendKeys(Keys.TAB);
     action.perform();
     action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	}

}
