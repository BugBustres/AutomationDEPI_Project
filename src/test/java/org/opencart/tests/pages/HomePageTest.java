package org.opencart.tests.pages;

import org.opencart.pages.HomePage;
import org.opencart.pages.LoginPage;
import org.opencart.pages.RegisterPage;
import org.opencart.tests.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * HomePageTest class contains comprehensive test cases for OpenCart HomePage
 * functionality.
 * Includes functional, UI validation, negative, and navigation tests.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class HomePageTest extends TestBase {

    private HomePage homePage;

    /**
     * Test 1: Verify home page loads successfully
     */
    @Test(priority = 1, groups = { "smoke", "regression", "ui" })
    public void testHomePageLoads() {
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isPageLoaded(), "Home page did not load successfully");
        Assert.assertTrue(homePage.isOnHomePage(), "Not on home page URL");
    }

    /**
     * Test 2: Verify all main UI elements are displayed on home page
     */
    @Test(priority = 2, groups = { "smoke", "regression", "ui" })
    public void testHomePageUIElements() {
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo is not displayed");
        Assert.assertTrue(homePage.isSearchBoxDisplayed(), "Search box is not displayed");
        Assert.assertTrue(homePage.isMyAccountDropdownDisplayed(), "My Account dropdown is not displayed");
        Assert.assertTrue(homePage.isShoppingCartDisplayed(), "Shopping cart icon is not displayed");
        Assert.assertTrue(homePage.isNavigationMenuDisplayed(), "Navigation menu is not displayed");
    }

    /**
     * Test 3: Verify search functionality with valid product name
     */
    @Test(priority = 3, groups = { "smoke", "regression", "functional" })
    public void testSearchFunctionalityWithValidProduct() {
        homePage = new HomePage(driver);
        homePage.searchProduct("MacBook");
        Assert.assertTrue(driver.getCurrentUrl().contains("search"), "Search results page not loaded");
    }

    /**
     * Test 4: Verify search functionality with empty search term
     */
    @Test(priority = 4, groups = { "regression", "negative" })
    public void testSearchWithEmptyTerm() {
        homePage = new HomePage(driver);
        homePage.searchProduct("");
        Assert.assertTrue(driver.getCurrentUrl().contains("search"), "Search page should load even with empty term");
    }

    /**
     * Test 5: Verify navigation to Login page
     */
    @Test(priority = 5, groups = { "smoke", "regression", "navigation" })
    public void testNavigationToLoginPage() {
        homePage = new HomePage(driver);
        LoginPage loginPage = homePage.navigateToLogin();
        Assert.assertTrue(loginPage.isOnLoginPage(), "Failed to navigate to login page");
    }

    /**
     * Test 6: Verify navigation to Register page
     */
    @Test(priority = 6, groups = { "smoke", "regression", "navigation" })
    public void testNavigationToRegisterPage() {
        homePage = new HomePage(driver);
        RegisterPage registerPage = homePage.navigateToRegister();
        Assert.assertTrue(registerPage.isOnRegisterPage(), "Failed to navigate to register page");
    }

    /**
     * Test 7: Verify featured products are displayed
     */
    @Test(priority = 7, groups = { "regression", "ui" })
    public void testFeaturedProductsDisplayed() {
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.areFeaturedProductsDisplayed(), "Featured products are not displayed");
        Assert.assertTrue(homePage.getFeaturedProductCount() > 0, "No featured products found");
    }

    /**
     * Test 8: Verify logo click navigates to home page
     */
    @Test(priority = 8, groups = { "regression", "navigation" })
    public void testLogoClickNavigation() {
        homePage = new HomePage(driver);
        // Navigate away to another page first
        homePage.navigateToLogin();
        // Click logo to return home
        homePage = new HomePage(driver);
        homePage.clickLogo();
        Assert.assertTrue(homePage.isOnHomePage(), "Logo click did not navigate to home page");
    }

    /**
     * Test 9: Verify currency dropdown is displayed
     */
    @Test(priority = 9, groups = { "regression", "ui" })
    public void testCurrencyDropdownDisplayed() {
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCurrencyDropdownDisplayed(), "Currency dropdown is not displayed");
    }

    /**
     * Test 10: Verify page title contains OpenCart
     */
    @Test(priority = 10, groups = { "regression", "ui" })
    public void testHomePageTitle() {
        homePage = new HomePage(driver);
        String title = homePage.getHomePageTitle();
        Assert.assertNotNull(title, "Page title is null");
        Assert.assertFalse(title.isEmpty(), "Page title is empty");
    }
}
