package com.laxman.uiautomation.tests;

import com.laxman.uiautomation.base.BaseTest;
import com.laxman.uiautomation.pages.HomePage;
import com.laxman.uiautomation.pages.LoginPage;
import com.laxman.uiautomation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(description = "Valid user can login", groups = {"smoke", "login"})
    public void validLogin_shouldNavigateToHomePage() {
        String username = ConfigReader.getProperty("validUserEmail");
        String password = ConfigReader.getProperty("validUserPassword");

        LoginPage loginPage = new LoginPage();
        loginPage.loginAs(username, password);

        Assert.assertTrue(loginPage.isUserLoggedIn(),
                "User should be logged in and welcome message should be visible");
    }


    @Test(description = "Invalid credentials should show error message", groups = {"regression", "login"})
    public void invalidLogin_shouldShowErrorMessage() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginAs("invalid@example.com", "WrongPassword!");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.toLowerCase().contains("invalid"),
                "Error message should mention invalid credentials, but was: " + error);
    }
}
