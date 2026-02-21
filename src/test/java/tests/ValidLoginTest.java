package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.FrameBaseClass;
import pages.LoginPage;

public class ValidLoginTest extends FrameBaseClass {

	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password, String expectedMessage) {
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(username, password);
		
		String actualMessage = driver.findElement(By.id("flash")).getText();
		
		Assert.assertTrue(actualMessage.contains(expectedMessage));
	}
		
		@DataProvider(name = "loginData")
		public Object[][] loginData(){
			return new Object[][] {
				{"tomsmith", "SuperSecretPassword!", "You logged into a secure area!"},
				{"wrongUser", "wrongPass", "Your username is invalid"}
			};
			}
			
		}

