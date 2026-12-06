
package org.test.qa;

import java.io.IOException;

import org.base.qa.TestBase;
import org.base.qa.Login_page;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends TestBase {

    Login_page lp;

    // Constructor
    public LoginTest() throws IOException {
        super();
    }

    // Browser setup
    @BeforeMethod
    public void setup() {

        initialization();

        lp = new Login_page(driver);
    }

    // TC00_1 - Verify Login with Valid Credentials
    @Test
    public void TC00_1_VerifyValidLogin() {

        lp.loginsaucedemo("standard_user", "secret_sauce");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory.html"),
            "Login failed - Home page is not displayed"
        );
    }

    // Close browser
    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
