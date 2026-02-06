package com.laxman.uiautomation.pages;

import com.laxman.uiautomation.base.DriverFactory;
import com.laxman.uiautomation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    //Represents logged‑in home with search and cart.

    private final WebDriver driver;

    private final By userNameLabel = By.cssSelector(".header-user-name");
    private final By searchInput = By.name("search");
    private final By searchButton = By.cssSelector("button[data-test='search-btn']");
    private final By cartIcon = By.id("cart-icon");

    public HomePage() {
        this.driver = DriverFactory.getDriver();
    }

    public boolean isUserLoggedIn() {
        try {
            WebElement user = WaitUtils.waitForVisible(userNameLabel);
            return user.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public ProductListPage searchFor(String productName) {
        WebElement searchBox = WaitUtils.waitForVisible(searchInput);
        searchBox.clear();
        searchBox.sendKeys(productName);
        WaitUtils.waitForClickable(searchButton).click();
        return new ProductListPage();
    }

    public CartPage openCart() {
        WaitUtils.waitForClickable(cartIcon).click();
        return new CartPage();
    }
}
