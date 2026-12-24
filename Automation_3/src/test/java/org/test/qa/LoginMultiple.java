
package org.test.qa;

import org.base.qa.BaseClass;
import org.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginMultiple extends BaseClass {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] {

            {"standard_user", "secret_sauce", true},
            {"problem_user", "secret_sauce", true},
            {"performance_glitch_user", "secret_sauce", true},
            {"invalid_user", "wrong_password", false},
            {"locked_out_user", "secret_sauce", false}

        };
    }

    @Test(dataProvider = "loginData")
    public void loginWithMultipleUsers(
            String username,
            String password,
            boolean expectedResult) {

        LoginPage login = new LoginPage(driver);

        login.login(username, password);

        if (expectedResult) {

            Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Login failed for: " + username
            );

            System.out.println("Login successful: " + username);

        } else {

            Assert.assertTrue(
                login.getErrorMessage().length() > 0,
                "Expected error message not displayed for: " + username
            );

            System.out.println("Login failed as expected: " + username);
        }
    }
}
