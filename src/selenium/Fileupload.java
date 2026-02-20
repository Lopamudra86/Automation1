package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fileupload {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		
		WebElement singlefile=driver.findElement(By.id("singleFileInput"));
		String filepath="C:\\Users\\Meenakshi\\Pictures\\Screenshots\\Screenshot 2023-09-30 202849.png";
		singlefile.sendKeys(filepath);
		
		 WebElement multiplefile=driver.findElement(By.id("multipleFilesInput"));
		 String filepath1="C:\\Users\\Meenakshi\\Pictures\\Screenshots\\Screenshot 2023-09-30 204102.png";
		 	String filepath2="C:\\Users\\Meenakshi\\Pictures\\Screenshots\\Screenshot 2023-12-16 145241.png";
		 		multiplefile.sendKeys(filepath1+ "\n" +filepath2);
		
			

	}

}
