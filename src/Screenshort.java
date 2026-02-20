import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshort {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
        driver.get("https://pharmacy.amazon.com/?nodl=0&ref_=nav_cs_pharmacy");
        driver.manage().window().maximize();
        TakesScreenshot TS=(TakesScreenshot)driver;
        File Productpage=TS.getScreenshotAs(OutputType.FILE);
        File ProductTRG=new File("C:\\Users\\Meenakshi\\eclipse-workspace\\Automation1\\Screenshot\\AmazonProduct.png");
        FileUtils.copyFile(Productpage, ProductTRG);
        
        

	}

}
