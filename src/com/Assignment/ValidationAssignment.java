package com.Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationAssignment {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrom.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
         ChromeDriver driver=new ChromeDriver();
         driver.get("https://www.bing.com/");
         driver.manage().window().maximize();
         
         
        String ExpectedResult ="Search - Microsoft Bing";
         System.out.println(ExpectedResult);
         
        String ActualResult= driver.getTitle();
        System.out.println(ActualResult);
        
        if(ExpectedResult.equals(ActualResult))
        {
        	System.out.println("Both Are Macth");
        }
        else
        {
        	System.out.println("Both Are Not Macth");
        }
        if(ExpectedResult.equalsIgnoreCase(ActualResult))
        {
        	System.out.println("pass");      
        }
        else
        {
        	System.out.println("Fail");
        }
        if(ExpectedResult.contains(ActualResult))
        {
        	System.out.println("Macth");
        }
        else
        {
        	System.out.println("Dose Not Macth");
        }
	}

}
