package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ISelect;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		
		Select dropdown=new Select(driver.findElement(By.id("user_title")));
		//index
		//dropdown.selectByIndex(4);
		
		
		//value
		//dropdown.selectByValue("Duke");
		
		
		
		//visible text
		dropdown.selectByVisibleText("Lord");
		
	//Thread.sleep(3000);
		driver.findElement(By.name("firstname")).sendKeys("Lopa");
		driver.findElement(By.name("lastname")).sendKeys("kaza");
		driver.findElement(By.name("phone")).sendKeys("9555145255");
		
		
		Select dropdown1=new Select(driver.findElement(By.id("user_dateofbirth_1i")));
		dropdown1.selectByVisibleText("1937");
		
		

		Select dropdown2=new Select(driver.findElement(By.id("user_dateofbirth_2i")));
		dropdown2.selectByVisibleText("January");
		
		driver.findElement(By.id("licencetype_f")).click();
		
		Select dropdown3=new Select(driver.findElement(By.id("user_licenceperiod")));		
		dropdown3.selectByIndex(3);
		
		Select dropdown4=new Select(driver.findElement(By.id("user_occupation_id")));
		dropdown4.selectByValue("4");
		
		driver.findElement(By.name("street")).sendKeys("jack street");
		driver.findElement(By.name("city")).sendKeys("texas");
		driver.findElement(By.name("county")).sendKeys("usa");
		driver.findElement(By.name("post_code")).sendKeys("25855");
		driver.findElement(By.name("email")).sendKeys("lmnbhn@gmail");
		driver.findElement(By.name("password")).sendKeys("lopa");
		driver.findElement(By.name("c_password")).sendKeys("lopa");
		
		driver.findElement(By.name("submit")).click();
		driver.findElement(By.name("email")).sendKeys("lmnbhn@gmail");
		driver.findElement(By.name("password")).sendKeys("lopa");
		driver.findElement(By.name("submit")).click();
		
		
		
		
		

	}

}
