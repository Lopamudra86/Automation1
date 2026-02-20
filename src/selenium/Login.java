package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.name("uid")).sendKeys("mngr652810");
		driver.findElement(By.name("password")).sendKeys("amEsuqy");
		Thread.sleep(3000);
		driver.findElement(By.name("btnLogin")).click();
		
		

	}

}
