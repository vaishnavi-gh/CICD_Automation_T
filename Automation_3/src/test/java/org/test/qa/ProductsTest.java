package org.test.qa;

import org.base.qa.BaseClass;
import org.pages.LoginPage;
import org.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest extends BaseClass {

  
    @Test
    public void verifyProductsPage() {

        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);

        Assert.assertEquals(products.getPageTitle(), "Products");

        System.out.println("Products page verified successfully");
    }
    @Test
    public void verifyAddToCart() {

        LoginPage login = new LoginPage(driver);

        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);

        products.addProductToCart();

        products.openCart();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart.html"));

        System.out.println("Product added to cart successfully");
    }
}
