package selenium;

import java.beans.Visibility;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Calenderdatepicker {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.id("datepicker")).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ui-datepicker-div")));
		
		
		String month=driver.findElement(By.className("ui-datepicker-month")).getText();
		String year=driver.findElement(By.className("ui-datepicker-year")).getText();
		
		while(!(month.equals("June") && year.equals("2030"))) {
			//date picker for prev date
			//driver.findElement(By.xpath("//a[@data-handler='prev']")).click();
			
			//date picker next
			driver.findElement(By.xpath("//a[@data-handler='next']")).click();
			
			 month=driver.findElement(By.className("ui-datepicker-month")).getText();
			 year=driver.findElement(By.className("ui-datepicker-year")).getText();
				
			
			
		}
driver.findElement(By.xpath("//a[@data-date='30']")).click();

	}

}
