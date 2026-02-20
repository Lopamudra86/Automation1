package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();

		List <WebElement> cb=driver.findElements(By.xpath("//*[@type='checkbox']"));
				System.out.println(cb.size());
				//for(int i=0;i<=cb.size();i++) {
				//	cb.get(i).click();
					
					for(WebElement wb:cb) {
					wb.click();
					
					
					}
					
					
	}

//}
}