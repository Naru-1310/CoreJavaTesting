package com.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAssignment {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
         ChromeDriver driver=new ChromeDriver();
         driver.get("https://www.myntra.com/shop/home-living");
         driver.manage().window().maximize();
         
//         WebElement user=driver.findElement(By.id("username"));
//         user.sendKeys("ejagruti");
//         WebElement pass=driver.findElement(By.id("password"));
//         pass.sendKeys("Admin@123");
//         WebElement login=driver.findElement(By.cssSelector(".form-container > button:nth-child(3)"));
// 	    login.click();
         WebElement men=driver.findElement(By.xpath("/html/body/div[1]/div/div/header/div[2]/nav/div/div[1]/div/a"));
         Actions men1=new Actions(driver);
         men1.moveToElement(men).build().perform();
         
         Thread.sleep(3000);
         
         WebElement women=driver.findElement(By.xpath("/html/body/div[1]/div/div/header/div[2]/nav/div/div[2]/div/a"));
         Actions women2=new Actions(driver);
         women2.moveToElement(women).build().perform();
         
         Thread.sleep(3000);
  	    
 	    WebElement mouse=driver.findElement(By.xpath("/html/body/div[1]/div/div/header/div[2]/nav/div/div[3]"));
 	    Actions action=new Actions(driver);
 	    action.moveToElement(mouse).build().perform();
 	    
 	    Thread.sleep(3000);
 	    
 	    WebElement home=driver.findElement(By.xpath("/html/body/div[1]/div/div/header/div[2]/nav/div/div[4]/div/a"));
 	    Actions home2=new Actions(driver);
 	    home2.moveToElement(home).build().perform();
 	    
 	    Thread.sleep(3000);
 	    
 	    WebElement beatue=driver.findElement(By.xpath("/html/body/div[1]/div/div/header/div[2]/nav/div/div[5]/div/a"));
 	    Actions beatue1=new Actions(driver);
 	   beatue1.moveToElement(beatue).build().perform();
 	   
 	   Thread.sleep(2000);
 	   
 	    WebElement genz=driver.findElement(By.xpath("/html/body/div[1]/div/div/header/div[2]/nav/div/div[6]/div/a"));
 	    Actions genz1=new Actions(driver);
 	    genz1.moveToElement(genz).build().perform();
 	    
 	    driver.findElement(By.xpath("/html/body/div[2]/div/main/div[2]/div/h1")).click();
 	    
	}

}
