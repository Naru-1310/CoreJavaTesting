package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.remote.server.handler.SendKeys;

public class LocatorsExample {

	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
         ChromeDriver driver=new ChromeDriver();
         driver.get("https://www.facebook.com/");
         driver.manage().window().maximize();
         driver.navigate().refresh();
         
         //Method No1
         
 //        driver.findElement(By.id("email")).sendKeys("99218214871"); 
//         driver.findElement(By.id("pass")).sendKeys("Ram@1234");
        
        
         //Method No2
        
//        WebElement userName=driver.findElement(By.id("email"));
//        userName.sendKeys("Full Stack Testing");

         //3rd Method 
//        String userNameProperty="Testing";
//        By userName1=By.id("email");
//       WebElement user=driver.findElement(userName1);
//       user.sendKeys( userNameProperty);
//       
//    WebElement password= driver.findElement(By.id("pass"));  
//       password.sendKeys("Ram@123");
       
       //name
//       
//       WebElement user=driver.findElement(By.name("email"));
//       user.sendKeys("core Java");
//       
//        WebElement pass=driver.findElement(By.name("pass"));
//        pass.sendKeys("Tool");
//        
//        WebElement login=driver.findElement(By.name("login"));
//        login.click();
        
        
         //ClassName
         
        // class name WebElement is Always identify first field only in a web page 
         
//         WebElement user=driver.findElement(By.className("inputtext"));  // ClassName Always find the first value
//         user.sendKeys("Automastion");
//         WebElement pass=driver.findElement(By.className("inputtext"));
//         pass.sendKeys("Ram@123");
         
         //LinkText =--> we need the provide full link (if you take some part then it is dosent accepct 
         //if you provide a full link as linktext as need to full link of webelement
         
//         WebElement forgoten=driver.findElement(By.linkText("Forgotten account?"));
//         forgoten.click(); 
         
 //        WebElement sing1=driver.findElementByLinkText("Sign up for Facebook");
 //        sing1.click();
         //partiallinkText =--> some part  proivid a link it is nothing but partialLinkText
         //
         
//       driver.findElement(By.partialLinkText("Forgotten account?")).click();
//       driver.findElement(By.partialLinkText("Forgotten ")).click();
//       driver.findElement(By.partialLinkText("?")).click();
         
        // WebElement sing=driver.findElement(By.partialLinkText("up"));
         //sing.click();
         
         //Tagname
         
//         List<WebElement> obj=driver.findElements(By.tagName("a"));
//         int list=obj.size();
//        // System.out.println(list);
//         System.out.println(obj.size());
       
        
         //Xpath 2Types
         //a. Absolute X path: Full Copy xpath Syntax: driver.findElement(By.Xpath(“xpath root expression”));
        //b. Relative X path: Copy Xpath       Syntax: driver.findElement(By.Xpath(“//tagname[@attribute=’value’]”));
         
         
         //a. Absolute X path: Full Copy xpath 
//         WebElement xpath=driver.findElementByXPath("/html/body/div[1]/div[1]/div[1]/div/div[2]/div[2]/form/div/div[1]/input");
//         xpath.sendKeys("Ram");
//         
         //b. Relative X path: Copy Xpath   
//         WebElement xpath2=driver.findElement(By.xpath("//*[@id=\"pass\"]"));
//         xpath2.sendKeys("Full stack Testing");
         
        // WebElement relative=driver.findElement(By.xpath("//input[@autocomplete='username']"));
        // relative.sendKeys("testing");
         
         
         //CSS Selector
         //Syntax:
        // driver.findElement(By.CssSelector(“tagname[attribute=’value’]”));
        
         WebElement username=driver.findElement(By.cssSelector("#email"));
         username.sendKeys("Username");
         
         WebElement pass=driver.findElement(By.cssSelector("input[id='pass']"));
        pass.sendKeys("Live@123");
        
        
        
	}

}
