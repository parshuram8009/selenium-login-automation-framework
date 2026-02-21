package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.FrameBaseClass;
import pages.LoginPage;

public class BlankUsernameTest extends FrameBaseClass {
	
	@Test
	public void blankusernametest() {
		
		LoginPage loginpage =  new LoginPage(driver);
		
		loginpage.login("", "SuperSecretPassword!");
		
		String message = driver.findElement(By.id("flash")).getText();
		
		Assert.assertTrue(message.contains("Your username is invalid"));
		
	}
	
}
