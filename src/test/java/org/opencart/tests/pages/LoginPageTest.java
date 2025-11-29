package org.opencart.tests.pages;

import org.opencart.pages.HomePage;
import org.opencart.pages.LoginPage;
import org.opencart.tests.base.TestBase;
import org.opencart.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * LoginPageTest class contains comprehensive test cases for OpenCart LoginPage
 * functionality.
 * Includes functional, UI validation, negative, and security tests.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class LoginPageTest extends TestBase {

    private LoginPage loginPage;

    @BeforeMethod
    public void setupLoginPage() {
        HomePage homePage = new HomePage(driver);
        loginPage = homePage.navigateToLogin();
    }

    /**
     * Test 1: Verify login page loads successfully
     */
    @Test(priority = 1, groups = { "smoke", "regression", "ui" })
    public void testLoginPageLoads() {
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page did not load");
        Assert.assertTrue(loginPage.isOnLoginPage(), "Not on login page URL");
    }

    /**
     * Test 2: Verify all UI elements are displayed
     */
    @Test(priority = 2, groups = { "regression", "ui" })
    public void testLoginPageUIElements() {
        Assert.assertTrue(loginPage.isEmailInputDisplayed(), "Email input not displayed");
        Assert.assertTrue(loginPage.isPasswordInputDisplayed(), "Password input not displayed");
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button not displayed");
        Assert.assertTrue(loginPage.isForgotPasswordLinkDisplayed(), "Forgot password link not displayed");
        Assert.assertTrue(loginPage.isNewCustomerSectionDisplayed(), "New customer section not displayed");
    }

    /**
     * Test 3: Verify successful login with valid credentials
     */
    @Test(priority = 3, groups = { "smoke", "regression", "functional" })
    public void testSuccessfulLogin() {
        loginPage.login(ConfigReader.getTestEmail(), ConfigReader.getTestPassword());
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login was not successful");
    }

    /**
     * Test 4: Verify login with invalid email
     */
    @Test(priority = 4, groups = { "regression", "negative" })
    public void testLoginWithInvalidEmail() {
        loginPage.login("invalid@example.com", "wrongpassword");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message not displayed for invalid credentials");
    }

    /**
     * Test 5: Verify login with empty fields
     */
    @Test(priority = 5, groups = { "regression", "negative" })
    public void testLoginWithEmptyFields() {
        loginPage.clickLoginButton();
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message not displayed for empty fields");
    }

    /**
     * Test 6: Verify forgot password link functionality
     */
    @Test(priority = 6, groups = { "regression", "navigation" })
    public void testForgotPasswordLink() {
        loginPage.clickForgotPassword();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("forgotten"), "Forgot password page not loaded");
    }

    /**
     * Test 7: Verify navigation to register page
     */
    @Test(priority = 7, groups = { "regression", "navigation" })
    public void testNavigationToRegisterPage() {
        loginPage.navigateToRegister();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("register"), "Register page not loaded");
    }

    /**
     * Test 8: Verify login with valid email but invalid password
     */
    @Test(priority = 8, groups = { "regression", "negative" })
    public void testLoginWithInvalidPassword() {
        loginPage.login(ConfigReader.getTestEmail(), "wrongpassword123");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message not displayed for wrong password");
    }

    /**
     * Test 9: Verify email and password field labels
     */
    @Test(priority = 9, groups = { "regression", "ui" })
    public void testFieldLabels() {
        String emailLabel = loginPage.getEmailLabel();
        String passwordLabel = loginPage.getPasswordLabel();
        Assert.assertNotNull(emailLabel, "Email label is null");
        Assert.assertNotNull(passwordLabel, "Password label is null");
    }

    /**
     * Test 10: Verify login button is enabled
     */
    @Test(priority = 10, groups = { "regression", "ui" })
    public void testLoginButtonEnabled() {
        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button is not enabled");
    }
}
