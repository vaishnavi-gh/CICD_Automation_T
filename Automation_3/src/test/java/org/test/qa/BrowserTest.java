
package org.test.qa;


import org.base.qa.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserTest extends BaseClass {

    @Test
    public void verifyWebsiteTitle() {

        String actualTitle = driver.getTitle();

        System.out.println("Page Title: " + actualTitle);

        Assert.assertEquals(actualTitle, "Swag Labs");

    }
}
