package com.WaitMethod;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitMethodExample {

	private static final String ExpectedCondiitions = null;

	public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    driver.manage().window().maximize();
    
    //1.Implicit wait
    driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
    
	WebElement username1=driver.findElement(By.name("username"));
	username1.sendKeys("Admin");
	
	WebElement password=driver.findElement(By.name("password"));
	password.sendKeys("admin123");
	
	WebElement login=driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
	login.click();
	
	
	driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p")).click();
	
	//driver.findElement(By.linkText("Logout")).click();
	
	//2.Explicit Wait
	//Two Type
	//Example 1: Visibility
//	By logoutproprty=By.linkText("Logout");
//	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//	wait.until(ExpectedConditions.visibilityOfElementLocated(logoutproprty));
//	WebElement logout=driver.findElement(logoutproprty);
//	logout.click();	
	
	//Example 2: Clickable
	By logoutproprty=By.linkText("Logout");
//	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//	wait.until(ExpectedConditions.elementToBeClickable(logoutproprty));
//	WebElement logout=driver.findElement(logoutproprty);
//	logout.click();	

	//.3 Fluent Wait
	
	FluentWait<WebDriver>wait=new FluentWait<WebDriver>(driver);
	wait.withTimeout(Duration.ofSeconds(30));
	wait.pollingEvery(Duration.ofSeconds(5));
	wait.ignoring(NoSuchElementException.class);
	wait.until(ExpectedConditions.elementToBeClickable(logoutproprty));
	WebElement logout=driver.findElement(logoutproprty);
	logout.click();
	
	
	
	}
}
