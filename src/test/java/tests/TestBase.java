package tests;
 
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
 
public class TestBase {
	WebDriver driver;
	String baseURL = "https://edugate-liard.vercel.app/";
    @BeforeTest
    public void openBrowser() {
    	driver = new EdgeDriver();
    	driver.manage().window().maximize();
    	driver.navigate().to(baseURL);
    }
 
    @AfterTest
    public void closeBrowser() {
    	driver.close();
    }
}