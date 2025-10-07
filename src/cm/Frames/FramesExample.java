package cm.Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FramesExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Desktop\\LiveTechJava\\CoreJava\\Browsers\\chromedriver.exe");
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		
		
		WebElement framproperty=driver.findElement(By.className("demo-frame"));
		
		//1.To Enter: driver.switchTo().frame(“framename/frameid/index”)
		
		driver.switchTo().frame(framproperty);
		
		WebElement drag=driver.findElement(By.id("draggable"));
		System.out.println(drag.getText());
		WebElement drop=driver.findElement(By.id("droppable"));
		System.out.println(drop.getText());
		
		Actions action=new Actions(driver);
		action.dragAndDrop(drag, drop).build().perform();
		
		//2.To Exit: driver.switchTo().defaultcontent()
		
		driver.switchTo().defaultContent();		
		WebElement resizableproperty=driver.findElement(By.linkText("Resizable"));
		resizableproperty.click();
	}

}
