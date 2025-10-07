package com.Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonAssignment2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
	    ChromeDriver driver=new ChromeDriver();
	    driver.get("https://omayo.blogspot.com/");
	    driver.manage().window().maximize();
	    
	    WebElement groupelement=driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[3]/div/aside/div[1]/div[15]/div[1]"));
	     List<WebElement>group1=groupelement.findElements(By.name("vehicle"));
//	     System.out.println( groupelement.getSize());
	     int sizeelement=group1.size();
	     System.out.println(sizeelement);
	     for(int i=0;i<group1.size();i++)
	     {
	    	 Thread.sleep(3000);
	    	 group1.get(i).click();
	    	 Thread.sleep(3000);
	     }
	     for(int j=0;j<group1.size();j++)
	     {
	    	 String element=group1.get(j).getAttribute("value") +" "+ group1.get(j).getAttribute("checked");
	        System.out.println(element);
	     }
	}

}
