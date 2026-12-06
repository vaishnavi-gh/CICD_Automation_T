package org.testrunner.qa;

import java.io.IOException;

import org.base.qa.TestBase;
import org.pages.qa.ExcelReader;
import org.pages.qa.Login_page;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends TestBase {

	Login_page lp;

	public LoginTest() throws IOException {
		super();
	}

	@BeforeMethod
	public void setup() {
		initialization();
		lp = new Login_page(driver);
	}

	@Test(dataProvider = "getData")
	public void TC00_1_Login(String un, String pwd) {

		lp.loginsaucedemo(un, pwd);

	}

	@DataProvider

	public Object[][] getData() throws Exception {
		Object[][] obj = ExcelReader.getTestData("loginData");

		return obj;
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {

		Thread.sleep(2000);
		driver.quit();
	}

}
