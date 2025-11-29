package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * CartPage class represents the OpenCart shopping cart page.
 * Contains all locators and methods related to cart management.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class CartPage extends BasePage {

    // ==================== Locators ====================

    private final By pageHeading = By.cssSelector("h1");
    private final By cartTable = By.cssSelector(".table-responsive");
    private final By cartItems = By.cssSelector("tbody tr");
    private final By productNames = By.cssSelector("td.text-left a");
    private final By productPrices = By.cssSelector("td.text-right");
    private final By quantityInputs = By.cssSelector("input[name^='quantity']");
    private final By updateButtons = By.cssSelector("button[data-original-title='Update']");
    private final By removeButtons = By.cssSelector("button[data-original-title='Remove']");
    private final By continueShoppingButton = By.linkText("Continue Shopping");
    private final By checkoutButton = By.linkText("Checkout");
    private final By couponLink = By.linkText("Use Coupon Code");
    private final By couponInput = By.id("input-coupon");
    private final By applyCouponButton = By.id("button-coupon");
    private final By estimateShippingLink = By.linkText("Estimate Shipping & Taxes");
    private final By countryDropdown = By.id("input-country");
    private final By stateDropdown = By.id("input-zone");
    private final By postcodeInput = By.id("input-postcode");
    private final By getQuotesButton = By.id("button-quote");
    private final By subTotal = By.xpath("//td[contains(text(),'Sub-Total')]/following-sibling::td");
    private final By total = By.xpath("//td[contains(text(),'Total')]/following-sibling::td");
    private final By emptyCartMessage = By.cssSelector("#content p");
    private final By successMessage = By.cssSelector(".alert-success");
    private final By errorMessage = By.cssSelector(".alert-danger");

    // ==================== Constructor ====================

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Page Actions ====================

    /**
     * Get list of cart items
     * 
     * @return List of cart item WebElements
     */
    public List<WebElement> getCartItems() {
        return findAll(cartItems);
    }

    /**
     * Get number of items in cart
     * 
     * @return Cart item count
     */
    public int getCartItemCount() {
        if (isCartEmpty()) {
            return 0;
        }
        return getCartItems().size();
    }

    /**
     * Update quantity for a cart item
     * 
     * @param itemIndex Index of the cart item (0-based)
     * @param quantity  New quantity
     */
    public void updateQuantity(int itemIndex, String quantity) {
        List<WebElement> quantityFields = findAll(quantityInputs);
        if (itemIndex < quantityFields.size()) {
            WebElement qtyField = quantityFields.get(itemIndex);
            qtyField.clear();
            qtyField.sendKeys(quantity);

            List<WebElement> updateBtns = findAll(updateButtons);
            if (itemIndex < updateBtns.size()) {
                updateBtns.get(itemIndex).click();
            }
        }
    }

    /**
     * Remove item from cart
     * 
     * @param itemIndex Index of the cart item (0-based)
     */
    public void removeItem(int itemIndex) {
        List<WebElement> removeBtns = findAll(removeButtons);
        if (itemIndex < removeBtns.size()) {
            removeBtns.get(itemIndex).click();
        }
    }

    /**
     * Click continue shopping button
     */
    public void clickContinueShopping() {
        click(continueShoppingButton);
    }

    /**
     * Proceed to checkout
     * 
     * @return CheckoutPage instance
     */
    public CheckoutPage proceedToCheckout() {
        click(checkoutButton);
        return new CheckoutPage(driver);
    }

    /**
     * Apply coupon code
     * 
     * @param couponCode Coupon code to apply
     */
    public void applyCoupon(String couponCode) {
        click(couponLink);
        waitForVisibility(couponInput);
        set(couponInput, couponCode);
        click(applyCouponButton);
    }

    /**
     * Estimate shipping
     * 
     * @param country  Country name
     * @param state    State/Province name
     * @param postcode Postal code
     */
    public void estimateShipping(String country, String state, String postcode) {
        click(estimateShippingLink);
        waitForVisibility(countryDropdown);
        selectByText(countryDropdown, country);
        waitForVisibility(stateDropdown);
        selectByText(stateDropdown, state);
        set(postcodeInput, postcode);
        click(getQuotesButton);
    }

    /**
     * Clear all items from cart
     */
    public void clearCart() {
        int itemCount = getCartItemCount();
        for (int i = itemCount - 1; i >= 0; i--) {
            removeItem(0); // Always remove first item as indices shift
            try {
                Thread.sleep(500); // Small wait for cart to update
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // ==================== Validation Methods ====================

    /**
     * Check if cart page is loaded
     * 
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(pageHeading);
    }

    /**
     * Check if cart is empty
     * 
     * @return true if cart is empty, false otherwise
     */
    public boolean isCartEmpty() {
        return isDisplayed(emptyCartMessage) &&
                getText(emptyCartMessage).contains("Your shopping cart is empty!");
    }

    /**
     * Get subtotal amount
     * 
     * @return Subtotal as string
     */
    public String getSubTotal() {
        return getText(subTotal);
    }

    /**
     * Get total amount
     * 
     * @return Total as string
     */
    public String getTotal() {
        return getText(total);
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
     * Verify cart table is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isCartTableDisplayed() {
        return isDisplayed(cartTable) && !isCartEmpty();
    }

    /**
     * Verify checkout button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isCheckoutButtonDisplayed() {
        return isDisplayed(checkoutButton);
    }

    /**
     * Verify continue shopping button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isContinueShoppingButtonDisplayed() {
        return isDisplayed(continueShoppingButton);
    }

    /**
     * Get product name by index
     * 
     * @param index Product index (0-based)
     * @return Product name
     */
    public String getProductName(int index) {
        List<WebElement> names = findAll(productNames);
        if (index < names.size()) {
            return names.get(index).getText();
        }
        return "";
    }

    /**
     * Verify product exists in cart
     * 
     * @param productName Product name to check
     * @return true if product in cart, false otherwise
     */
    public boolean isProductInCart(String productName) {
        List<WebElement> names = findAll(productNames);
        for (WebElement name : names) {
            if (name.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get success message
     * 
     * @return Success message text
     */
    public String getSuccessMessage() {
        waitForVisibility(successMessage);
        return getText(successMessage);
    }

    /**
     * Check if success message is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            waitForVisibility(successMessage);
            return true;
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
        return getText(errorMessage);
    }

    /**
     * Verify current URL is cart page
     * 
     * @return true if on cart page, false otherwise
     */
    public boolean isOnCartPage() {
        return getCurrentUrl().contains("route=checkout/cart");
    }
}
