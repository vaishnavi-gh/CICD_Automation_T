
package org.test.qa;

import java.io.IOException;

import org.base.qa.TestBase;
import org.base.qa.Login_page;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test1 extends TestBase {

    Login_page lp;

    public Test1() throws IOException {
        super();
    }

    // Browser setup
    @BeforeMethod
    public void setup() {

        initialization();

        lp = new Login_page(driver);
    }

    // Multiple login test data
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] {

            {"standard_user", "secret_sauce", true},

            {"locked_out_user", "secret_sauce", false},

            {"problem_user", "secret_sauce", true},

            {"performance_glitch_user", "secret_sauce", true},

            {"invalid_user", "wrong_password", false}
        };
    }

    // Multiple login test
    @Test(dataProvider = "loginData")
    public void TC00_1_MultipleLoginTest(
            String username,
            String password,
            boolean expectedResult) {

        lp.loginsaucedemo(username, password);

        boolean actualResult = driver.getCurrentUrl()
                .contains("inventory.html");

        Assert.assertEquals(
                actualResult,
                expectedResult,
                "Login result does not match for user: " + username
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
