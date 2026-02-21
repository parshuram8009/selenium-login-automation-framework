package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class FrameBaseClass {

	protected WebDriver driver;
		
		//Setup
	@BeforeMethod
		public void setup() {
			
			driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://the-internet.herokuapp.com/login");
			
		}
		
		//close browser
	@AfterMethod
		public void tearDown() {
			
			driver.quit();		
			
		}
	}
	
