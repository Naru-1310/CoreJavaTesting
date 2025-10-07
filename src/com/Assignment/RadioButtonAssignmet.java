package com.Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonAssignmet {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
         ChromeDriver driver=new ChromeDriver();
         driver.get("https://echoecho.com/htmlforms10.htm");
         driver.manage().window().maximize();
         
         WebElement tabelproperty=driver.findElement(By.xpath("/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td"));
         List<WebElement>group2elements=tabelproperty.findElements(By.name("group2"));
	      System.out.println(group2elements.size());
	
	  for(int i=0;i<group2elements.size();i++)
	  {
		  Thread.sleep(3000);
		group2elements.get(i).click();
		Thread.sleep(3000);
		for(int j=0;j<group2elements.size();j++)
		{
			
			String elements=group2elements.get(j).getAttribute("value")+"  "+group2elements.get(j).getAttribute("checked");
		    System.out.println(elements);
		}
	}
	}

}
