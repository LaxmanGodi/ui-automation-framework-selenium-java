package com.laxman.uiautomation.tests;

import com.laxman.uiautomation.base.BaseTest;
import com.laxman.uiautomation.pages.CartPage;
import com.laxman.uiautomation.pages.HomePage;
import com.laxman.uiautomation.pages.LoginPage;
import com.laxman.uiautomation.pages.ProductListPage;
import com.laxman.uiautomation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeSuite extends BaseTest {

    //End‑to‑end-ish flow: login → search → open product → add to cart.

    @Test(description = "Smoke: login, search product and add first result to cart", groups = {"smoke"})
    public void smokeFlow_loginSearchAddToCart() {
        String email = ConfigReader.getProperty("validUserEmail");
        String password = ConfigReader.getProperty("validUserPassword");
        String product = ConfigReader.getProperty("smokeProductName");

        LoginPage loginPage = new LoginPage();
        HomePage homePage = loginPage.loginAs(email, password);

        Assert.assertTrue(homePage.isUserLoggedIn(), "User should be logged in");

        ProductListPage productListPage = homePage.searchFor(product);
        String firstTitle = productListPage.getFirstProductTitle();
        Assert.assertTrue(firstTitle.toLowerCase().contains(product.toLowerCase()),
                "First product title should contain search keyword");

        CartPage cartPage = productListPage.addFirstProductToCart();
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page should be visible");
        Assert.assertTrue(cartPage.getItemsCount() >= 1, "Cart items count should be at least 1");
    }
}
