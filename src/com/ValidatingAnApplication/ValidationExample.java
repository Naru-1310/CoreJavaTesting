package com.ValidatingAnApplication;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationExample {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
	     ChromeDriver driver=new ChromeDriver();
	     driver.get("https://www.facebook.com/");
	     driver.manage().window().maximize();
	     
	     
	     String ExpectedResult="Facebook – log in or sign up";
	     System.out.println(ExpectedResult);
	     
	     String ActualResult=driver.getTitle();
	     System.out.println(ActualResult);
	     
	     if(ExpectedResult.contentEquals(ActualResult))
	     {
	    	 System.out.println("Both Are Same");
	     }
	     else
	     {
	    	 System.out.println("Both Are Not same");
	     }
	     if(ExpectedResult.equalsIgnoreCase(ActualResult))
	     {
	    	 System.out.println("Macth");
	     }
	     else
	     {
	    	 System.out.println("Does Not Macth");
	     }
	     if(ActualResult.contains(ExpectedResult))
	     {
	    	 System.out.println("Pass");
	     }
	     else
	     {
	    	 System.out.println("Fail");
	     }
	}

}
