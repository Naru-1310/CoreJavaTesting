package com.RadioButton;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonExample {

	public static void main(String[] args) throws InterruptedException { 
		
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://echoecho.com/htmlforms10.htm#google_vignette");
	driver.manage().window().maximize();
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,1200)","");
	
	WebElement tableproperty=driver.findElement(By.xpath("/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td"));
	List<WebElement>group1elments=tableproperty.findElements(By.name("group1"));
//	int sizeOfGroup1=group1elments.size();
//	System.out.println(sizeOfGroup1);
	System.out.println(group1elments.size());
	
	for(int i=0;i<group1elments.size();i++)
      {
		Thread.sleep(3000);
		group1elments.get(i).click();
		Thread.sleep(3000);
	for(int j=0;j<group1elments.size();j++)
	{
		String elements=group1elments.get(j).getAttribute("value")+"   "+group1elments.get(j).getAttribute("checked");
	     System.out.println(elements);
	}
     }
	
	}

}
