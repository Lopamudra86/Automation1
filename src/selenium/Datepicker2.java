package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Datepicker2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
				driver.manage().window().maximize();
				
				
				driver.findElement(By.name("SelectedDate")).click();
				WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("ui-datepicker-calendar")));
				
				Select dropdown=new Select (driver.findElement(By.className("ui-datepicker-month")));
				dropdown.selectByVisibleText("Feb");
				Select dropdown1=new Select (driver.findElement(By.className("ui-datepicker-year")));
				dropdown1.selectByValue("2017");
				driver.findElement(By.xpath("//a[@data-date='7']")).click();
				
	}
}


