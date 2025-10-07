package com.BrowserInteractionCommands;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInteractionCommandExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(3000);
		
		
		//1.get();
		driver.get("https://www.facebook.com/login/");
		Thread.sleep(3000);
		//2.Maximize()
		driver.manage().window().maximize();
		
		//3.getTitle()
		String title=driver.getTitle();
		System.out.println(title);
		
		//4.getCurrentUrl()
		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		//5.getPageSource()
		String code=driver.getPageSource();
		System.out.println(code);
		
		//6.navigate().to()
		driver.navigate().to("https://www.flipkart.com/");
		
		Thread.sleep(3000);
		
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(3000);
		driver.close(); // only focused and current window will be close
		driver.quit();  // all open window will be close, all open tab will be close using by driver.quit();
	}

}
