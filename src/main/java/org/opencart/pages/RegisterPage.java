package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * RegisterPage class represents the OpenCart registration page.
 * Contains all locators and methods related to new customer registration.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class RegisterPage extends BasePage {

    // ==================== Locators ====================

    private final By firstNameInput = By.id("input-firstname");
    private final By lastNameInput = By.id("input-lastname");
    private final By emailInput = By.id("input-email");
    private final By passwordInput = By.id("input-password");
    private final By privacyPolicyCheckbox = By.name("agree");
    private final By continueButton = By.cssSelector("input[value='Continue']");
    private final By loginPageLink = By.linkText("login page");
    private final By pageHeading = By.cssSelector("h1");
    private final By errorMessages = By.cssSelector(".text-danger");
    private final By alertDanger = By.cssSelector(".alert-danger");
    private final By successMessage = By.cssSelector(".alert-success");
    private final By newsletterYesRadio = By.cssSelector("input[name='newsletter'][value='1']");
    private final By newsletterNoRadio = By.cssSelector("input[name='newsletter'][value='0']");
    private final By privacyPolicyLink = By.linkText("Privacy Policy");
    private final By firstNameLabel = By.xpath("//label[@for='input-firstname']");
    private final By lastNameLabel = By.xpath("//label[@for='input-lastname']");
    private final By emailLabel = By.xpath("//label[@for='input-email']");
    private final By passwordLabel = By.xpath("//label[@for='input-password']");

    // ==================== Constructor ====================

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Page Actions ====================

    /**
     * Fill registration form with all required details
     * 
     * @param firstName First name
     * @param lastName  Last name
     * @param email     Email address
     * @param password  Password
     */
    public void registerUser(String firstName, String lastName, String email, String password) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPassword(password);
        agreeToPrivacyPolicy();
        clickContinue();
    }

    /**
     * Fill registration form with newsletter subscription
     * 
     * @param firstName           First name
     * @param lastName            Last name
     * @param email               Email address
     * @param password            Password
     * @param subscribeNewsletter true to subscribe, false otherwise
     */
    public void registerUser(String firstName, String lastName, String email, String password,
            boolean subscribeNewsletter) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPassword(password);
        if (subscribeNewsletter) {
            selectNewsletterYes();
        }
        agreeToPrivacyPolicy();
        clickContinue();
    }

    /**
     * Enter first name
     * 
     * @param firstName First name
     */
    public void enterFirstName(String firstName) {
        set(firstNameInput, firstName);
    }

    /**
     * Enter last name
     * 
     * @param lastName Last name
     */
    public void enterLastName(String lastName) {
        set(lastNameInput, lastName);
    }

    /**
     * Enter email
     * 
     * @param email Email address
     */
    public void enterEmail(String email) {
        set(emailInput, email);
    }

    /**
     * Enter password
     * 
     * @param password Password
     */
    public void enterPassword(String password) {
        set(passwordInput, password);
    }

    /**
     * Select newsletter subscription - Yes
     */
    public void selectNewsletterYes() {
        click(newsletterYesRadio);
    }

    /**
     * Select newsletter subscription - No
     */
    public void selectNewsletterNo() {
        click(newsletterNoRadio);
    }

    /**
     * Agree to privacy policy
     */
    public void agreeToPrivacyPolicy() {
        if (!isSelected(privacyPolicyCheckbox)) {
            click(privacyPolicyCheckbox);
        }
    }

    /**
     * Click continue button
     */
    public void clickContinue() {
        click(continueButton);
    }

    /**
     * Click privacy policy link
     */
    public void clickPrivacyPolicyLink() {
        click(privacyPolicyLink);
    }

    /**
     * Navigate to login page
     * 
     * @return LoginPage instance
     */
    public LoginPage navigateToLogin() {
        click(loginPageLink);
        return new LoginPage(driver);
    }

    /**
     * Clear all registration fields
     */
    public void clearAllFields() {
        find(firstNameInput).clear();
        find(lastNameInput).clear();
        find(emailInput).clear();
        find(passwordInput).clear();
    }

    // ==================== Validation Methods ====================

    /**
     * Check if registration page is loaded
     * 
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(firstNameInput) && isDisplayed(lastNameInput) &&
                isDisplayed(emailInput) && isDisplayed(continueButton);
    }

    /**
     * Verify first name input is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isFirstNameInputDisplayed() {
        return isDisplayed(firstNameInput);
    }

    /**
     * Verify last name input is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isLastNameInputDisplayed() {
        return isDisplayed(lastNameInput);
    }

    /**
     * Verify email input is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isEmailInputDisplayed() {
        return isDisplayed(emailInput);
    }

    /**
     * Verify password input is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isPasswordInputDisplayed() {
        return isDisplayed(passwordInput);
    }

    /**
     * Verify privacy policy checkbox is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isPrivacyPolicyCheckboxDisplayed() {
        return isDisplayed(privacyPolicyCheckbox);
    }

    /**
     * Verify continue button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isContinueButtonDisplayed() {
        return isDisplayed(continueButton);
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
     * Get first name field error message
     * 
     * @return Error message for first name
     */
    public String getFirstNameError() {
        By firstNameError = By.xpath("//input[@id='input-firstname']/following-sibling::div");
        try {
            return getText(firstNameError);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Get general error/warning message
     * 
     * @return Alert message text
     */
    public String getAlertMessage() {
        if (isDisplayed(alertDanger)) {
            return getText(alertDanger);
        }
        return "";
    }

    /**
     * Check if error message is displayed
     * 
     * @return true if error displayed, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        return isDisplayed(alertDanger);
    }

    /**
     * Get success message
     * 
     * @return Success message text
     */
    public String getSuccessMessage() {
        return getText(successMessage);
    }

    /**
     * Check if success message is displayed
     * 
     * @return true if success message displayed, false otherwise
     */
    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    /**
     * Check if privacy policy is checked
     * 
     * @return true if checked, false otherwise
     */
    public boolean isPrivacyPolicyChecked() {
        return isSelected(privacyPolicyCheckbox);
    }

    /**
     * Verify registration is successful
     * 
     * @return true if successful, false otherwise
     */
    public boolean isRegistrationSuccessful() {
        String url = getCurrentUrl();
        return url.contains("route=account/success") || isSuccessMessageDisplayed();
    }

    /**
     * Get current page URL
     * 
     * @return Current URL
     */
    public String getRegisterPageUrl() {
        return getCurrentUrl();
    }

    /**
     * Verify URL contains register route
     * 
     * @return true if on register page, false otherwise
     */
    public boolean isOnRegisterPage() {
        return getCurrentUrl().contains("route=account/register");
    }

    /**
     * Check if continue button is enabled
     * 
     * @return true if enabled, false otherwise
     */
    public boolean isContinueButtonEnabled() {
        return isEnabled(continueButton);
    }
}
