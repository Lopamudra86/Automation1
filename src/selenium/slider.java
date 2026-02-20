package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class slider {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
    WebElement slider =driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
    Actions act=new Actions(driver);
    Thread.sleep(3000);
   act.dragAndDropBy(slider, -50, 0).perform();
    
   // Thread.sleep(3000);
    WebElement slider1=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[2]"));
    Actions act1=new Actions(driver);
    Thread.sleep(3000);
    act1.dragAndDropBy(slider1, 100, 0).perform();
	}

}


