package com.Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationURl {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.bing.com/");
        driver.manage().window().maximize();
		String ExpectedUrl="https://www.bing.com/";
		System.out.println(ExpectedUrl);
		
		String Actulurl=driver.getCurrentUrl();
		System.out.println(Actulurl);
		
		if(ExpectedUrl.contentEquals(Actulurl))
		{
			System.out.println("Test Case Pass");
		}
		else
		{
			System.out.println("Test Case Fail");
		}
	}

}
