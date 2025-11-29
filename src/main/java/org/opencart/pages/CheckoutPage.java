package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * CheckoutPage class represents the OpenCart checkout page.
 * Contains all locators and methods related to the checkout process.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class CheckoutPage extends BasePage {

    // ==================== Locators ====================

    private final By pageHeading = By.cssSelector("h1");
    private final By guestCheckoutRadio = By.cssSelector("input[value='guest']");
    private final By registerCheckoutRadio = By.cssSelector("input[value='register']");
    private final By returningCustomerRadio = By.cssSelector("input[value='returning']");
    private final By accountContinueButton = By.id("button-account");

    // Billing Details
    private final By firstNameInput = By.id("input-payment-firstname");
    private final By lastNameInput = By.id("input-payment-lastname");
    private final By emailInput = By.id("input-payment-email");
    private final By telephoneInput = By.id("input-payment-telephone");
    private final By address1Input = By.id("input-payment-address-1");
    private final By cityInput = By.id("input-payment-city");
    private final By postcodeInput = By.id("input-payment-postcode");
    private final By countryDropdown = By.id("input-payment-country");
    private final By stateDropdown = By.id("input-payment-zone");
    private final By billingContinueButton = By.id("button-guest");

    // Shipping
    private final By shippingMethodContinue = By.id("button-shipping-method");
    private final By shippingRadio = By.cssSelector("input[name='shipping_method']");

    // Payment
    private final By paymentMethodContinue = By.id("button-payment-method");
    private final By termsCheckbox = By.cssSelector("input[name='agree']");
    private final By paymentRadio = By.cssSelector("input[name='payment_method']");

    // Confirm Order
    private final By confirmOrderButton = By.id("button-confirm");
    private final By successHeading = By.cssSelector("#content h1");
    private final By successMessage = By.cssSelector("#content p");
    private final By errorMessage = By.cssSelector(".alert-danger");
    private final By warningMessage = By.cssSelector(".alert-warning");

    // ==================== Constructor ====================

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Page Actions ====================

    /**
     * Select guest checkout option
     */
    public void selectGuestCheckout() {
        click(guestCheckoutRadio);
        click(accountContinueButton);
    }

    /**
     * Select register account checkout option
     */
    public void selectRegisterCheckout() {
        click(registerCheckoutRadio);
        click(accountContinueButton);
    }

    /**
     * Select returning customer option
     */
    public void selectReturningCustomer() {
        click(returningCustomerRadio);
    }

    /**
     * Fill billing details for guest checkout
     * 
     * @param firstName First name
     * @param lastName  Last name
     * @param email     Email address
     * @param telephone Phone number
     * @param address   Address line 1
     * @param city      City
     * @param postcode  Postal code
     * @param country   Country name
     * @param state     State/Province name
     */
    public void fillBillingDetails(String firstName, String lastName, String email, String telephone,
            String address, String city, String postcode, String country, String state) {
        set(firstNameInput, firstName);
        set(lastNameInput, lastName);
        set(emailInput, email);
        set(telephoneInput, telephone);
        set(address1Input, address);
        set(cityInput, city);
        set(postcodeInput, postcode);
        selectByText(countryDropdown, country);
        waitForVisibility(stateDropdown);
        selectByText(stateDropdown, state);
    }

    /**
     * Click billing details continue button
     */
    public void clickBillingContinue() {
        click(billingContinueButton);
    }

    /**
     * Select shipping method and continue
     */
    public void selectShippingMethodAndContinue() {
        waitForVisibility(shippingRadio);
        if (!isSelected(shippingRadio)) {
            click(shippingRadio);
        }
        click(shippingMethodContinue);
    }

    /**
     * Accept terms and select payment method and continue
     */
    public void selectPaymentMethodAndContinue() {
        waitForVisibility(termsCheckbox);
        if (!isSelected(termsCheckbox)) {
            click(termsCheckbox);
        }
        click(paymentMethodContinue);
    }

    /**
     * Confirm the order
     */
    public void confirmOrder() {
        waitForVisibility(confirmOrderButton);
        click(confirmOrderButton);
    }

    /**
     * Complete full guest checkout process
     * 
     * @param firstName First name
     * @param lastName  Last name
     * @param email     Email
     * @param telephone Phone
     * @param address   Address
     * @param city      City
     * @param postcode  Postcode
     * @param country   Country
     * @param state     State
     */
    public void completeGuestCheckout(String firstName, String lastName, String email, String telephone,
            String address, String city, String postcode, String country, String state) {
        selectGuestCheckout();
        fillBillingDetails(firstName, lastName, email, telephone, address, city, postcode, country, state);
        clickBillingContinue();
        selectShippingMethodAndContinue();
        selectPaymentMethodAndContinue();
        confirmOrder();
    }

    // ==================== Validation Methods ====================

    /**
     * Check if checkout page is loaded
     * 
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(pageHeading);
    }

    /**
     * Get page heading
     * 
     * @return Page heading text
     */
    public String getPageHeading() {
        return getText(pageHeading);
    }

    /**
     * Verify guest checkout option is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isGuestCheckoutDisplayed() {
        return isDisplayed(guestCheckoutRadio);
    }

    /**
     * Verify register checkout option is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isRegisterCheckoutDisplayed() {
        return isDisplayed(registerCheckoutRadio);
    }

    /**
     * Check if terms checkbox is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isTermsCheckboxDisplayed() {
        try {
            waitForVisibility(termsCheckbox);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if confirm order button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isConfirmOrderButtonDisplayed() {
        try {
            waitForVisibility(confirmOrderButton);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get success message after order placement
     * 
     * @return Success message text
     */
    public String getSuccessMessage() {
        waitForVisibility(successMessage);
        return getText(successMessage);
    }

    /**
     * Get success heading
     * 
     * @return Success heading text
     */
    public String getSuccessHeading() {
        waitForVisibility(successHeading);
        return getText(successHeading);
    }

    /**
     * Check if order was successful
     * 
     * @return true if order successful, false otherwise
     */
    public boolean isOrderSuccessful() {
        try {
            String heading = getSuccessHeading();
            return heading.contains("been placed") || heading.contains("successfully");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get error message
     * 
     * @return Error message text
     */
    public String getErrorMessage() {
        try {
            waitForVisibility(errorMessage);
            return getText(errorMessage);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if error message is displayed
     * 
     * @return true if error displayed, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    /**
     * Get warning message
     * 
     * @return Warning message text
     */
    public String getWarningMessage() {
        try {
            return getText(warningMessage);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Verify checkout URL
     * 
     * @return true if on checkout page, false otherwise
     */
    public boolean isOnCheckoutPage() {
        return getCurrentUrl().contains("route=checkout/checkout");
    }
}
