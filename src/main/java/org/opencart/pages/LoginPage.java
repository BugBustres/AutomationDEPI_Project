package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage class represents the OpenCart login page.
 * Contains all locators and methods related to user authentication.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class LoginPage extends BasePage {

    // ==================== Locators ====================

    private final By emailInput = By.id("input-email");
    private final By passwordInput = By.id("input-password");
    private final By loginButton = By.cssSelector("input[value='Login']");
    private final By forgotPasswordLink = By.linkText("Forgotten Password");
    private final By newCustomerSection = By.cssSelector(".well:nth-of-type(1)");
    private final By continueToRegisterButton = By.linkText("Continue");
    private final By errorMessage = By.cssSelector(".alert-danger");
    private final By logoutMessage = By.cssSelector(".alert-success");
    private final By pageHeading = By.cssSelector("h2");
    private final By loginForm = By.cssSelector("#content .well form");
    private final By emailLabel = By.xpath("//label[@for='input-email']");
    private final By passwordLabel = By.xpath("//label[@for='input-password']");

    // ==================== Constructor ====================

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Page Actions ====================

    /**
     * Perform login with email and password
     * 
     * @param email    User email address
     * @param password User password
     */
    public void login(String email, String password) {
        set(emailInput, email);
        set(passwordInput, password);
        click(loginButton);
    }

    /**
     * Enter email only
     * 
     * @param email Email address
     */
    public void enterEmail(String email) {
        set(emailInput, email);
    }

    /**
     * Enter password only
     * 
     * @param password Password
     */
    public void enterPassword(String password) {
        set(passwordInput, password);
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        click(loginButton);
    }

    /**
     * Click forgot password link
     */
    public void clickForgotPassword() {
        click(forgotPasswordLink);
    }

    /**
     * Navigate to register page
     * 
     * @return RegisterPage instance
     */
    public RegisterPage navigateToRegister() {
        click(continueToRegisterButton);
        return new RegisterPage(driver);
    }

    /**
     * Clear email field
     */
    public void clearEmail() {
        find(emailInput).clear();
    }

    /**
     * Clear password field
     */
    public void clearPassword() {
        find(passwordInput).clear();
    }

    /**
     * Clear all login fields
     */
    public void clearAllFields() {
        clearEmail();
        clearPassword();
    }

    // ==================== Validation Methods ====================

    /**
     * Check if login page is loaded
     * 
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(emailInput) && isDisplayed(passwordInput) && isDisplayed(loginButton);
    }

    /**
     * Check if email input is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isEmailInputDisplayed() {
        return isDisplayed(emailInput);
    }

    /**
     * Check if password input is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isPasswordInputDisplayed() {
        return isDisplayed(passwordInput);
    }

    /**
     * Check if login button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }

    /**
     * Check if forgot password link is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isForgotPasswordLinkDisplayed() {
        return isDisplayed(forgotPasswordLink);
    }

    /**
     * Check if new customer section is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isNewCustomerSectionDisplayed() {
        return isDisplayed(newCustomerSection);
    }

    /**
     * Get error message text
     * 
     * @return Error message as string
     */
    public String getErrorMessage() {
        waitForVisibility(errorMessage);
        return getText(errorMessage);
    }

    /**
     * Check if error message is displayed
     * 
     * @return true if error displayed, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        try {
            waitForVisibility(errorMessage);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get logout success message
     * 
     * @return Logout message text
     */
    public String getLogoutMessage() {
        return getText(logoutMessage);
    }

    /**
     * Check if logout message is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isLogoutMessageDisplayed() {
        return isDisplayed(logoutMessage);
    }

    /**
     * Get page heading text
     * 
     * @return Page heading
     */
    public String getPageHeading() {
        return getText(pageHeading);
    }

    /**
     * Verify login form is displayed
     * 
     * @return true if form displayed, false otherwise
     */
    public boolean isLoginFormDisplayed() {
        return isDisplayed(loginForm);
    }

    /**
     * Get current page URL
     * 
     * @return Current URL
     */
    public String getLoginPageUrl() {
        return getCurrentUrl();
    }

    /**
     * Verify URL contains login route
     * 
     * @return true if on login page, false otherwise
     */
    public boolean isOnLoginPage() {
        return getCurrentUrl().contains("route=account/login");
    }

    /**
     * Get email label text
     * 
     * @return Email label
     */
    public String getEmailLabel() {
        return getText(emailLabel);
    }

    /**
     * Get password label text
     * 
     * @return Password label
     */
    public String getPasswordLabel() {
        return getText(passwordLabel);
    }

    /**
     * Check if login button is enabled
     * 
     * @return true if enabled, false otherwise
     */
    public boolean isLoginButtonEnabled() {
        return isEnabled(loginButton);
    }

    /**
     * Verify successful login by checking URL change
     * 
     * @return true if logged in successfully, false otherwise
     */
    public boolean isLoginSuccessful() {
        String url = getCurrentUrl();
        return url.contains("route=account/account") || url.contains("account/account");
    }
}
