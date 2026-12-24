package org.test.qa;

import org.base.qa.BaseClass;
import org.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {

	@Test
	public void validLoginTest() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		String actualUrl = driver.getCurrentUrl();

		Assert.assertTrue(actualUrl.contains("inventory.html"), "Login was unsuccessful");

	}

	@Test
	public void invalidLoginTest() {

		LoginPage login = new LoginPage(driver);

		login.login("invalid_user", "wrong_password");

		String actualMessage = login.getErrorMessage();

		Assert.assertTrue(actualMessage.contains("Username and password do not match"), "Error message is incorrect");
	}
}
