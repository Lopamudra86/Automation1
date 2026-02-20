package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class notepad {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://anotepad.com/");
		driver.manage().window().maximize();
		
		Select dropdown=new Select(driver.findElement(By.id("noteTypeDropdown")));
		dropdown.selectByContainsVisibleText("Plain Text Note");                            

	}

}
