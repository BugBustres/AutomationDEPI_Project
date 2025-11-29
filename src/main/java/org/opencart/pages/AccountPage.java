package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * AccountPage class represents the OpenCart user account dashboard page.
 * Contains all locators and methods related to account management.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class AccountPage extends BasePage {

    // ==================== Locators ====================

    private final By pageHeading = By.cssSelector("h2");
    private final By myAccountHeading = By.cssSelector("#content h2:nth-of-type(1)");
    private final By editAccountLink = By.linkText("Edit Account");
    private final By changePasswordLink = By.linkText("Password");
    private final By addressBookLink = By.linkText("Address Book");
    private final By wishListLink = By.linkText("Wish List");
    private final By orderHistoryLink = By.linkText("Order History");
    private final By downloadsLink = By.linkText("Downloads");
    private final By rewardPointsLink = By.linkText("Reward Points");
    private final By returnsLink = By.linkText("Returns");
    private final By transactionsLink = By.linkText("Transactions");
    private final By newsletterLink = By.linkText("Newsletter");
    private final By recurringPaymentsLink = By.linkText("Recurring payments");
    private final By logoutLink = By.linkText("Logout");
    private final By continueLink = By.linkText("Continue");
    private final By successMessage = By.cssSelector(".alert-success");
    private final By accountMenu = By.cssSelector("#content .list-group");
    private final By myOrders = By.cssSelector("#content h2:nth-of-type(2)");

    // ==================== Constructor ====================

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Page Actions ====================

    /**
     * Navigate to Edit Account page
     */
    public void clickEditAccount() {
        click(editAccountLink);
    }

    /**
     * Navigate to Change Password page
     */
    public void clickChangePassword() {
        click(changePasswordLink);
    }

    /**
     * Navigate to Address Book page
     */
    public void clickAddressBook() {
        click(addressBookLink);
    }

    /**
     * Navigate to Wish List page
     */
    public void clickWishList() {
        click(wishListLink);
    }

    /**
     * Navigate to Order History page
     */
    public void clickOrderHistory() {
        click(orderHistoryLink);
    }

    /**
     * Navigate to Downloads page
     */
    public void clickDownloads() {
        click(downloadsLink);
    }

    /**
     * Navigate to Reward Points page
     */
    public void clickRewardPoints() {
        click(rewardPointsLink);
    }

    /**
     * Navigate to Returns page
     */
    public void clickReturns() {
        click(returnsLink);
    }

    /**
     * Navigate to Transactions page
     */
    public void clickTransactions() {
        click(transactionsLink);
    }

    /**
     * Navigate to Newsletter page
     */
    public void clickNewsletter() {
        click(newsletterLink);
    }

    /**
     * Navigate to Recurring Payments page
     */
    public void clickRecurringPayments() {
        click(recurringPaymentsLink);
    }

    /**
     * Logout from account
     * 
     * @return LoginPage instance
     */
    public LoginPage logout() {
        click(logoutLink);
        return new LoginPage(driver);
    }

    /**
     * Click continue button
     */
    public void clickContinue() {
        click(continueLink);
    }

    // ==================== Validation Methods ====================

    /**
     * Check if account page is loaded
     * 
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(myAccountHeading) && isDisplayed(accountMenu);
    }

    /**
     * Get page heading text
     * 
     * @return Page heading
     */
    public String getPageHeading() {
        return getText(myAccountHeading);
    }

    /**
     * Verify edit account link is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isEditAccountLinkDisplayed() {
        return isDisplayed(editAccountLink);
    }

    /**
     * Verify change password link is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isChangePasswordLinkDisplayed() {
        return isDisplayed(changePasswordLink);
    }

    /**
     * Verify address book link is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isAddressBookLinkDisplayed() {
        return isDisplayed(addressBookLink);
    }

    /**
     * Verify wish list link is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isWishListLinkDisplayed() {
        return isDisplayed(wishListLink);
    }

    /**
     * Verify order history link is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isOrderHistoryLinkDisplayed() {
        return isDisplayed(orderHistoryLink);
    }

    /**
     * Verify logout link is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isLogoutLinkDisplayed() {
        return isDisplayed(logoutLink);
    }

    /**
     * Verify newsletter link is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isNewsletterLinkDisplayed() {
        return isDisplayed(newsletterLink);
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
     * Verify account menu is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isAccountMenuDisplayed() {
        return isDisplayed(accountMenu);
    }

    /**
     * Verify user is logged in
     * 
     * @return true if logged in, false otherwise
     */
    public boolean isUserLoggedIn() {
        String url = getCurrentUrl();
        return url.contains("route=account/account") && isDisplayed(logoutLink);
    }

    /**
     * Verify current URL is account page
     * 
     * @return true if on account page, false otherwise
     */
    public boolean isOnAccountPage() {
        return getCurrentUrl().contains("route=account/account");
    }

    /**
     * Get current page URL
     * 
     * @return Current URL
     */
    public String getAccountPageUrl() {
        return getCurrentUrl();
    }

    /**
     * Verify all main account links are displayed
     * 
     * @return true if all links displayed, false otherwise
     */
    public boolean areAllAccountLinksDisplayed() {
        return isEditAccountLinkDisplayed() &&
                isChangePasswordLinkDisplayed() &&
                isAddressBookLinkDisplayed() &&
                isOrderHistoryLinkDisplayed() &&
                isLogoutLinkDisplayed();
    }
}
