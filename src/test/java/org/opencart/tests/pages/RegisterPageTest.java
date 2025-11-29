package org.opencart.tests.pages;

import org.opencart.pages.HomePage;
import org.opencart.pages.RegisterPage;
import org.opencart.tests.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * RegisterPageTest class contains comprehensive test cases for OpenCart
 * RegisterPage functionality.
 * Includes functional, UI validation, negative, and form validation tests.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class RegisterPageTest extends TestBase {

    private RegisterPage registerPage;

    @BeforeMethod
    public void setupRegisterPage() {
        HomePage homePage = new HomePage(driver);
        registerPage = homePage.navigateToRegister();
    }

    /**
     * Test 1: Verify register page loads successfully
     */
    @Test(priority = 1, groups = { "smoke", "regression", "ui" })
    public void testRegisterPageLoads() {
        Assert.assertTrue(registerPage.isPageLoaded(), "Register page did not load");
        Assert.assertTrue(registerPage.isOnRegisterPage(), "Not on register page URL");
    }

    /**
     * Test 2: Verify all form fields are displayed
     */
    @Test(priority = 2, groups = { "regression", "ui" })
    public void testRegistrationFormFieldsDisplayed() {
        Assert.assertTrue(registerPage.isFirstNameInputDisplayed(), "First name field not displayed");
        Assert.assertTrue(registerPage.isLastNameInputDisplayed(), "Last name field not displayed");
        Assert.assertTrue(registerPage.isEmailInputDisplayed(), "Email field not displayed");
        Assert.assertTrue(registerPage.isPasswordInputDisplayed(), "Password field not displayed");
        Assert.assertTrue(registerPage.isPrivacyPolicyCheckboxDisplayed(), "Privacy policy checkbox not displayed");
        Assert.assertTrue(registerPage.isContinueButtonDisplayed(), "Continue button not displayed");
    }

    /**
     * Test 3: Verify registration with all required fields (using unique email)
     */
    @Test(priority = 3, groups = { "smoke", "regression", "functional" })
    public void testSuccessfulRegistration() {
        String uniqueEmail = "testuser" + System.currentTimeMillis() + "@example.com";
        registerPage.registerUser("John", "Doe", uniqueEmail, "Pass@123");
        // Give time for registration to process
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }
        // Check if registration was successful (either success page or account page)
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("success") || url.contains("account"), "Registration did not complete");
    }

    /**
     * Test 4: Verify registration with empty fields shows error
     */
    @Test(priority = 4, groups = { "regression", "negative" })
    public void testRegistrationWithEmptyFields() {
        registerPage.clickContinue();
        Assert.assertTrue(registerPage.isErrorMessageDisplayed() ||
                !registerPage.getFirstNameError().isEmpty(),
                "No error displayed for empty fields");
    }

    /**
     * Test 5: Verify privacy policy must be accepted
     */
    @Test(priority = 5, groups = { "regression", "validation" })
    public void testPrivacyPolicyValidation() {
        registerPage.enterFirstName("Test");
        registerPage.enterLastName("User");
        registerPage.enterEmail("test@example.com");
        registerPage.enterPassword("password123");
        // Don't check privacy policy
        registerPage.clickContinue();
        Assert.assertTrue(registerPage.isErrorMessageDisplayed(), "Should show error when privacy policy not accepted");
    }

    /**
     * Test 6: Verify registration with duplicate email
     */
    @Test(priority = 6, groups = { "regression", "negative" })
    public void testRegistrationWithDuplicateEmail() {
        registerPage.registerUser("John", "Doe", "test@example.com", "password123");
        // Check for error or warning message
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
        }
        boolean hasError = registerPage.isErrorMessageDisplayed() ||
                !registerPage.getAlertMessage().isEmpty();
        Assert.assertTrue(hasError, "Should show error for duplicate email");
    }

    /**
     * Test 7: Verify navigation to login page
     */
    @Test(priority = 7, groups = { "regression", "navigation" })
    public void testNavigationToLoginPage() {
        registerPage.navigateToLogin();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("login"), "Failed to navigate to login page");
    }

    /**
     * Test 8: Verify page heading is correct
     */
    @Test(priority = 8, groups = { "regression", "ui" })
    public void testPageHeading() {
        String heading = registerPage.getPageHeading();
        Assert.assertNotNull(heading, "Page heading is null");
        Assert.assertFalse(heading.isEmpty(), "Page heading is empty");
    }

    /**
     * Test 9: Verify continue button is enabled
     */
    @Test(priority = 9, groups = { "regression", "ui" })
    public void testContinueButtonEnabled() {
        Assert.assertTrue(registerPage.isContinueButtonEnabled(), "Continue button should be enabled");
    }

    /**
     * Test 10: Verify registration with newsletter subscription
     */
    @Test(priority = 10, groups = { "regression", "functional" })
    public void testRegistrationWithNewsletter() {
        String uniqueEmail = "newsletter" + System.currentTimeMillis() + "@example.com";
        registerPage.registerUser("Jane", "Smith", uniqueEmail, "Pass@456", true);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("success") || url.contains("account"),
                "Registration with newsletter failed");
    }
}
