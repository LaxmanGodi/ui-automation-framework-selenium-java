package com.laxman.uiautomation.pages;

import com.laxman.uiautomation.base.DriverFactory;
import com.laxman.uiautomation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductListPage {

    private final WebDriver driver;

    private final By firstProductTitle = By.cssSelector(".product-card:first-of-type .product-title");
    private final By firstProductAddToCartButton = By.cssSelector(".product-card:first-of-type button.add-to-cart");

    public ProductListPage() {
        this.driver = DriverFactory.getDriver();
    }

    public String getFirstProductTitle() {
        return WaitUtils.waitForVisible(firstProductTitle).getText().trim();
    }

    public CartPage addFirstProductToCart() {
        WaitUtils.waitForClickable(firstProductAddToCartButton).click();
        return new CartPage();
    }
}
