
package org.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {

    private WebDriver driver;

    // Locators
    private By pageTitle = By.className("title");
    private By products = By.className("inventory_item");
    private By sortDropdown = By.className("product_sort_container");
    private By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get page title
    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

//    // Get total product count
//    public int getProductCount() {
//        List<WebElement> productList = driver.findElements(products);
//        return productList.size();
//    }
//
//    // Sort products by price: Low to High
//    public void sortByPriceLowToHigh() {
//        Select select = new Select(driver.findElement(sortDropdown));
//        select.selectByValue("lohi");
//    }
//
    // Add product to cart
    public void addProductToCart() {
        driver.findElement(addToCartButton).click();
    }

//    // Get cart item count
//    public int getCartBadgeCount() {
//        List<WebElement> badge = driver.findElements(cartBadge);
//
//        if (badge.isEmpty()) {
//            return 0;
//        }
//
//        return Integer.parseInt(badge.get(0).getText());
//    }

    // Open shopping cart
    public void openCart() {
        driver.findElement(cartIcon).click();
    }
}
