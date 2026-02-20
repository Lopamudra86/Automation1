package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Draganddrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		//Thread.sleep(10000);
		WebElement drag=driver.findElement(By.id("draggable"));
		
		WebElement drop=driver.findElement(By.id("droppable"));
		Thread.sleep(5000);
		Actions act=new Actions(driver);
		act.dragAndDrop(drag, drop).perform();
		Thread.sleep(3000);
		act.clickAndHold(drag).moveToElement(drop,-150,0).release().perform();
				
		//act.dragAndDrop(drop, drag).perform();
		

	}

}
