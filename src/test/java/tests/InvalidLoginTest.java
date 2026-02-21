package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.FrameBaseClass;
import pages.LoginPage;

public class InvalidLoginTest extends FrameBaseClass {

	@Test
	public void invalidlaunch() {
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("jack", "SuperSecret!");
		//capture flash message
		String message = driver.findElement(By.id("flash")).getText();
		//assert it contains
		Assert.assertTrue(message.contains("Your username is invalid!"));
		
	}
	
	
}
