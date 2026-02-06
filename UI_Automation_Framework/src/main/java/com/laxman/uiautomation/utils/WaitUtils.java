package com.laxman.uiautomation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static com.laxman.uiautomation.base.DriverFactory.getDriver;

public class WaitUtils {

    //Central place for explicit waits so you don’t repeat WebDriverWait everywhere.

    private static WebDriverWait getWait() {
        int timeout = ConfigReader.getInt("explicitWait", 15);
        return new WebDriverWait(getDriver(), Duration.ofSeconds(timeout));
    }

    public static WebElement waitForVisible(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForUrlContains(String fragment) {
        return getWait().until(ExpectedConditions.urlContains(fragment));
    }

    // Add this before your wait to debug
    public void debugElement(By locator) {
        // Check if element exists in DOM
        List<WebElement> elements = getDriver().findElements(locator);
        System.out.println("Elements found in DOM: " + elements.size());

        if (elements.size() > 0) {
            System.out.println("Element displayed: " + elements.get(0).isDisplayed());
            System.out.println("Element enabled: " + elements.get(0).isEnabled());
            System.out.println("Element location: " + elements.get(0).getLocation());
        }

        // Print current URL
        System.out.println("Current URL: " + getDriver().getCurrentUrl());

        // Check for iframes
        System.out.println("Number of iframes: " + getDriver().findElements(By.tagName("iframe")).size());
    }
    // Switch to iframe before finding element
   /* public void enterEmail(String email) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));

        // Switch to iframe if exists
        try {
            getDriver().switchTo().frame(0); // or by name/id
        } catch (Exception e) {
            System.out.println("No iframe found, continuing...");
        }

        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("input-email"))
        );
        emailInput.sendKeys(email);

        // Switch back to main content
        getDriver().switchTo().defaultContent();
    }

    */

  /*  public void enterEmail(String email) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));

        // Wait for loading overlay to disappear first
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("loading-spinner")));
        } catch (Exception e) {
            System.out.println("No loading overlay found");
        }

        // Now wait for element visibility
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("input-email"))
        );
        emailInput.sendKeys(email);
    }

   */

    public void enterEmail(String email) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));

        // Use presence instead of visibility
        WebElement emailInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("input-email"))
        );

        // Use JavaScript to set value if standard sendKeys fails
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].value = arguments[1];", emailInput, email);

        // Trigger input/change events if needed
        js.executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", emailInput);
    }



}
