package com.laxman.uiautomation.pages;

import com.laxman.uiautomation.base.DriverFactory;
import com.laxman.uiautomation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private final WebDriver driver;

    private final By cartItemsCount = By.cssSelector(".cart-items-count");
    private final By cartPageHeader = By.cssSelector("h1.cart-title");

    public CartPage() {
        this.driver = DriverFactory.getDriver();
    }

    public boolean isCartPageDisplayed() {
        return WaitUtils.waitForVisible(cartPageHeader).isDisplayed();
    }

    public int getItemsCount() {
        String text = WaitUtils.waitForVisible(cartItemsCount).getText().trim();
        return Integer.parseInt(text);
    }
}

//Replace CSS selectors with real ones from your target demo site (e.g., https://demo.opencart.com or https://bstackdemo.com).