package selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("selenium");
		driver.findElement(By.className("wikipedia-search-button")).click();
		
		
		driver.findElement(By.linkText("Selenium")).click();
		driver.findElement(By.partialLinkText(" in biology")).click();
		driver.findElement(By.linkText("Selenium (software)")).click();
		
		
		//set is collection in java which is used to store multiple window id
		//List is collection in java which is used to store multiple elements

		Set<String> wh=driver.getWindowHandles();
		for(String wind:wh) {
			String title =driver.switchTo().window(wind).getTitle();
			
			
			if (title.equals("Selenium - Wikipedia")) {
				driver.findElement(By.xpath("//*[@id=\"ca-history\"]/a/span")).click();
				Thread.sleep(3000);
			}
			if (title.equals("Selenium in biology - Wikipedia")) {
				driver.findElement(By.xpath("//*[@id=\"ca-edit\"]/a/span")).click();
				driver.findElement(By.xpath("//*[@id=\"mw-teleport-target\"]/div[3]/div/div[1]/div[2]/div[3]/div/span[1]/a/span[2]")).click();
				Thread.sleep(4000);
			}
			else if(title.equals("Selenium (software) - Wikipedia")) {
				driver.findElement(By.xpath("//*[@id=\"ca-talk\"]/a/span")).click();
			}
			}
			
			}
		
		

	}



