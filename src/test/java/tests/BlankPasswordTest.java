package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.FrameBaseClass;
import pages.LoginPage;

public class BlankPasswordTest extends FrameBaseClass {
	
	@Test
	public void blankpasswordlogin() {
		
		LoginPage loginpage = new LoginPage(driver);
		
		loginpage.login("tomsmith", "");
		
		String message = driver.findElement(By.id("flash")).getText();
		
		Assert.assertTrue(message.contains("Your password is invalid"));
		
	}
	
}
