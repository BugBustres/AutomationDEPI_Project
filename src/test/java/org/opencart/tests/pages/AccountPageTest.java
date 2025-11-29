package org.opencart.tests.pages;

import org.opencart.pages.AccountPage;
import org.opencart.pages.HomePage;
import org.opencart.pages.LoginPage;
import org.opencart.tests.base.TestBase;
import org.opencart.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * AccountPageTest class contains comprehensive test cases for OpenCart
 * AccountPage functionality.
 * Includes functional, UI validation, account management, and navigation tests.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class AccountPageTest extends TestBase {

    private AccountPage accountPage;

    @BeforeMethod(groups = { "account", "authenticated" })
    public void setupAccountPage() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = homePage.navigateToLogin();
        loginPage.login(ConfigReader.getTestEmail(), ConfigReader.getTestPassword());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }
        accountPage = new AccountPage(driver);
    }

    /**
     * Test 1: Verify account page loads successfully after login
     */
    @Test(priority = 1, groups = { "smoke", "regression", "ui", "account", "authenticated" })
    public void testAccountPageLoads() {
        Assert.assertTrue(accountPage.isPageLoaded(), "Account page did not load");
        Assert.assertTrue(accountPage.isOnAccountPage(), "Not on account page URL");
    }

    /**
     * Test 2: Verify user is logged in
     */
    @Test(priority = 2, groups = { "smoke", "regression", "functional", "account", "authenticated" })
    public void testUserLoggedIn() {
        Assert.assertTrue(accountPage.isUserLoggedIn(), "User is not logged in");
    }

    /**
     * Test 3: Verify all account menu links are displayed
     */
    @Test(priority = 3, groups = { "regression", "ui", "account", "authenticated" })
    public void testAccountMenuLinksDisplayed() {
        Assert.assertTrue(accountPage.areAllAccountLinksDisplayed(), "Not all account links are displayed");
        Assert.assertTrue(accountPage.isEditAccountLinkDisplayed(), "Edit account link not displayed");
        Assert.assertTrue(accountPage.isChangePasswordLinkDisplayed(), "Change password link not displayed");
        Assert.assertTrue(accountPage.isAddressBookLinkDisplayed(), "Address book link not displayed");
        Assert.assertTrue(accountPage.isOrderHistoryLinkDisplayed(), "Order history link not displayed");
    }

    /**
     * Test 4: Verify logout link is displayed
     */
    @Test(priority = 4, groups = { "regression", "ui", "account", "authenticated" })
    public void testLogoutLinkDisplayed() {
        Assert.assertTrue(accountPage.isLogoutLinkDisplayed(), "Logout link not displayed");
    }

    /**
     * Test 5: Verify navigation to Edit Account page
     */
    @Test(priority = 5, groups = { "regression", "navigation", "account", "authenticated" })
    public void testNavigationToEditAccount() {
        accountPage.clickEditAccount();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("account/edit"), "Failed to navigate to edit account page");
    }

    /**
     * Test 6: Verify navigation to Order History page
     */
    @Test(priority = 6, groups = { "regression", "navigation", "account", "authenticated" })
    public void testNavigationToOrderHistory() {
        accountPage.clickOrderHistory();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("order"), "Failed to navigate to order history page");
    }

    /**
     * Test 7: Verify navigation to Address Book page
     */
    @Test(priority = 7, groups = { "regression", "navigation", "account", "authenticated" })
    public void testNavigationToAddressBook() {
        accountPage.clickAddressBook();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("address"), "Failed to navigate to address book page");
    }

    /**
     * Test 8: Verify page heading is correct
     */
    @Test(priority = 8, groups = { "regression", "ui", "account", "authenticated" })
    public void testAccountPageHeading() {
        String heading = accountPage.getPageHeading();
        Assert.assertNotNull(heading, "Page heading is null");
        Assert.assertFalse(heading.isEmpty(), "Page heading is empty");
    }

    /**
     * Test 9: Verify account menu is displayed
     */
    @Test(priority = 9, groups = { "regression", "ui", "account", "authenticated" })
    public void testAccountMenuDisplayed() {
        Assert.assertTrue(accountPage.isAccountMenuDisplayed(), "Account menu not displayed");
    }

    /**
     * Test 10: Verify logout functionality
     */
    @Test(priority = 10, groups = { "smoke", "regression", "functional", "account", "authenticated" })
    public void testLogoutFunctionality() {
        LoginPage loginPage = accountPage.logout();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
        }
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("logout") || url.contains("common/home"), "Logout did not complete");
    }
}
