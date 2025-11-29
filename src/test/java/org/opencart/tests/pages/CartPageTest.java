package org.opencart.tests.pages;

import org.opencart.pages.CartPage;
import org.opencart.pages.HomePage;
import org.opencart.tests.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * CartPageTest class contains comprehensive test cases for OpenCart CartPage
 * functionality.
 * Includes functional, UI validation, cart operations, and checkout tests.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class CartPageTest extends TestBase {

    private CartPage cartPage;
    private HomePage homePage;

    @BeforeMethod
    public void setupCartPage() {
        homePage = new HomePage(driver);
        // Add a product to cart first
        homePage.addFeaturedProductToCart(0);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }
        cartPage = homePage.navigateToCart();
    }

    /**
     * Test 1: Verify cart page loads successfully
     */
    @Test(priority = 1, groups = { "smoke", "regression", "ui" })
    public void testCartPageLoads() {
        Assert.assertTrue(cartPage.isPageLoaded(), "Cart page did not load");
        Assert.assertTrue(cartPage.isOnCartPage(), "Not on cart page URL");
    }

    /**
     * Test 2: Verify product added to cart is displayed
     */
    @Test(priority = 2, groups = { "smoke", "regression", "functional" })
    public void testProductDisplayedInCart() {
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart should not be empty after adding product");
        Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart item count is 0");
    }

    /**
     * Test 3: Verify cart table is displayed
     */
    @Test(priority = 3, groups = { "regression", "ui" })
    public void testCartTableDisplayed() {
        if (!cartPage.isCartEmpty()) {
            Assert.assertTrue(cartPage.isCartTableDisplayed(), "Cart table not displayed");
        }
    }

    /**
     * Test 4: Verify removing item from cart
     */
    @Test(priority = 4, groups = { "smoke", "regression", "functional" })
    public void testRemoveItemFromCart() {
        if (!cartPage.isCartEmpty()) {
            int initialCount = cartPage.getCartItemCount();
            cartPage.removeItem(0);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
            }
            int newCount = cartPage.getCartItemCount();
            Assert.assertTrue(newCount < initialCount || cartPage.isCartEmpty(), "Item was not removed");
        }
    }

    /**
     * Test 5: Verify checkout button is displayed
     */
    @Test(priority = 5, groups = { "regression", "ui" })
    public void testCheckoutButtonDisplayed() {
        if (!cartPage.isCartEmpty()) {
            Assert.assertTrue(cartPage.isCheckoutButtonDisplayed(), "Checkout button not displayed");
        }
    }

    /**
     * Test 6: Verify continue shopping button is displayed
     */
    @Test(priority = 6, groups = { "regression", "ui" })
    public void testContinueShoppingButtonDisplayed() {
        Assert.assertTrue(cartPage.isContinueShoppingButtonDisplayed(), "Continue shopping button not displayed");
    }

    /**
     * Test 7: Verify continue shopping functionality
     */
    @Test(priority = 7, groups = { "regression", "navigation" })
    public void testContinueShoppingNavigation() {
        cartPage.clickContinueShopping();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        String url = driver.getCurrentUrl();
        Assert.assertFalse(url.contains("checkout/cart"), "Should navigate away from cart page");
    }

    /**
     * Test 8: Verify cart totals are displayed
     */
    @Test(priority = 8, groups = { "regression", "ui" })
    public void testCartTotalsDisplayed() {
        if (!cartPage.isCartEmpty()) {
            String subTotal = cartPage.getSubTotal();
            String total = cartPage.getTotal();
            Assert.assertNotNull(subTotal, "Subtotal is null");
            Assert.assertNotNull(total, "Total is null");
        }
    }

    /**
     * Test 9: Verify empty cart message
     */
    @Test(priority = 9, groups = { "regression", "functional" })
    public void testEmptyCartMessage() {
        // Clear all items
        cartPage.clearCart();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty after clearing");
    }

    /**
     * Test 10: Verify page heading
     */
    @Test(priority = 10, groups = { "regression", "ui" })
    public void testCartPageHeading() {
        String heading = cartPage.getPageHeading();
        Assert.assertNotNull(heading, "Page heading is null");
        Assert.assertFalse(heading.isEmpty(), "Page heading is empty");
    }
}
