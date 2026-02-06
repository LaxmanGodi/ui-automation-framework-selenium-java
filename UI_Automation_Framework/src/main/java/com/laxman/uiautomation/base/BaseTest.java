package com.laxman.uiautomation.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.laxman.uiautomation.utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;  // Instance field

    @BeforeMethod
    public void setUp() {
        // Initialize driver BEFORE using it
        DriverFactory.initializeDriver(ConfigReader.getProperty("browser"));

        // Assign to instance field
        this.driver = DriverFactory.getDriver();

        // Load URL from properties file
        driver.get(ConfigReader.getProperty("baseUrl"));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
