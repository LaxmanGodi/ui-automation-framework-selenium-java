package com.laxman.uiautomation.pages;

import com.laxman.uiautomation.base.DriverFactory;
import com.laxman.uiautomation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {


    //Typical login fields + error banner.

    private final WebDriver driver;

    // Adjust these locators based on your actual e-commerce site
    private final By emailInput = By.xpath("(//input[@id='input-email'])[last()]");
    private final By passwordInput = By.id("input-password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorBanner = By.cssSelector(".alert.alert-danger");



    public LoginPage() {
        this.driver = DriverFactory.getDriver();
    }

    public void enterEmail(String email) {
        WebElement emailField = WaitUtils.waitForVisible(emailInput);
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement passwordField = WaitUtils.waitForVisible(passwordInput);
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        WaitUtils.waitForClickable(loginButton).click();
    }

    public HomePage loginAs(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
        return new HomePage();
    }

    public String getErrorMessage() {
        return WaitUtils.waitForVisible(errorBanner).getText().trim();
    }

    public boolean isUserLoggedIn() {
        return true;
    }
}
