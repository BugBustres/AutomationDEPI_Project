package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * HomePage class represents the OpenCart home/landing page.
 * Contains all locators and methods related to home page interactions.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class HomePage extends BasePage {
    
    // ==================== Locators ====================
    
    private final By logo = By.cssSelector("#logo a");
    private final By searchInput = By.name("search");
    private final By searchButton = By.cssSelector("button.btn-default");
    private final By myAccountDropdown = By.xpath("//a[@title='My Account']");
    private final By registerLink = By.linkText("Register");
    private final By loginLink = By.linkText("Login");
    private final By shoppingCartIcon = By.cssSelector("a[title='Shopping Cart']");
    private final By checkoutLink = By.linkText("Checkout");
    private final By featuredProducts = By.cssSelector(".product-layout.product-grid");
    private final By featuredProductTitles = By.cssSelector(".product-thumb h4 a");
    private final By addToCartButtons = By.cssSelector("button[onclick*='cart.add']");
    private final By currencyDropdown = By.cssSelector("#form-currency button");
    private final By currencyOptions = By.cssSelector("#form-currency ul li");
    private final By cartTotal = By.id("cart-total");
    private final By navigationMenu = By.cssSelector("#menu .nav");
    private final By desktopsMenu = By.linkText("Desktops");
    private final By laptopsMenu = By.linkText("Laptops & Notebooks");
    private final By componentsMenu = By.linkText("Components");
    private final By tabletsMenu = By.linkText("Tablets");
    private final By softwareMenu = By.linkText("Software");
    private final By phonesMenu = By.linkText("Phones & PDAs");
    private final By camerasMenu = By.linkText("Cameras");
    private final By mp3PlayersMenu = By.linkText("MP3 Players");
    private final By footerLinks = By.cssSelector("footer a");
    private final By slideshow = By.id("slideshow0");
    private final By successMessage = By.cssSelector(".alert-success");
    
    // ==================== Constructor ====================
    
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    // ==================== Page Actions ====================
    
    /**
     * Click on the logo to navigate to home page
     */
    public void clickLogo() {
        click(logo);
    }
    
    /**
     * Search for a product
     * @param searchTerm Product name or keyword to search
     */
    public void searchProduct(String searchTerm) {
        set(searchInput, searchTerm);
        click(searchButton);
    }
    
    /**
     * Click on My Account dropdown
     */
    public void clickMyAccountDropdown() {
        click(myAccountDropdown);
    }
    
    /**
     * Navigate to Register page
     * @return RegisterPage instance
     */
    public RegisterPage navigateToRegister() {
        clickMyAccountDropdown();
        waitForVisibility(registerLink);
        click(registerLink);
        return new RegisterPage(driver);
    }
    
    /**
     * Navigate to Login page
     * @return LoginPage instance
     */
    public LoginPage navigateToLogin() {
        clickMyAccountDropdown();
        waitForVisibility(loginLink);
        click(loginLink);
        return new LoginPage(driver);
    }
    
    /**
     * Click on shopping cart icon
     */
    public void clickShoppingCart() {
        click(shoppingCartIcon);
    }
    
    /**
     * Navigate to Cart page
     * @return CartPage instance
     */
    public CartPage navigateToCart() {
        click(shoppingCartIcon);
        return new CartPage(driver);
    }
    
    /**
     * Click on checkout link
     */
    public void clickCheckout() {
        click(checkoutLink);
    }
    
    /**
     * Get list of featured products
     * @return List of featured product WebElements
     */
    public List<WebElement> getFeaturedProducts() {
        return findAll(featuredProducts);
    }
    
    /**
     * Get count of featured products
     * @return Number of featured products displayed
     */
    public int getFeaturedProductCount() {
        return getFeaturedProducts().size();
    }
    
    /**
     * Click on a featured product by index
     * @param index Index of the product (0-based)
     */
    public void clickFeaturedProduct(int index) {
        List<WebElement> products = findAll(featuredProductTitles);
        if (index < products.size()) {
            products.get(index).click();
        }
    }
    
    /**
     * Add featured product to cart by index
     * @param index Index of the product (0-based)
     */
    public void addFeaturedProductToCart(int index) {
        List<WebElement> addButtons = findAll(addToCartButtons);
        if (index < addButtons.size()) {
            addButtons.get(index).click();
        }
    }
    
    /**
     * Change currency
     * @param currency Currency code (EUR, GBP, USD)
     */
    public void changeCurrency(String currency) {
        click(currencyDropdown);
        List<WebElement> options = findAll(currencyOptions);
        for (WebElement option : options) {
            if (option.getText().contains(currency)) {
                option.click();
                break;
            }
        }
    }
    
    /**
     * Navigate to Desktops category
     */
    public void navigateToDesktops() {
        hoverOver(desktopsMenu);
    }
    
    /**
     * Navigate to Laptops category
     */
    public void navigateToLaptops() {
        hoverOver(laptopsMenu);
    }
    
    /**
     * Click on a specific menu item
     * @param menuName Name of the menu item
     */
    public void clickMenu(String menuName) {
        By menuLocator = By.linkText(menuName);
        click(menuLocator);
    }
    
    /**
     * Get cart total text
     * @return Cart total as string
     */
    public String getCartTotal() {
        return getText(cartTotal);
    }
    
    /**
     * Get success message after adding to cart
     * @return Success message text
     */
    public String getSuccessMessage() {
        waitForVisibility(successMessage);
        return getText(successMessage);
    }
    
    // ==================== Validation Methods ====================
    
    /**
     * Check if home page is loaded
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(logo) && isDisplayed(searchInput);
    }
    
    /**
     * Verify logo is displayed
     * @return true if logo displayed, false otherwise
     */
    public boolean isLogoDisplayed() {
        return isDisplayed(logo);
    }
    
    /**
     * Verify search box is displayed
     * @return true if search box displayed, false otherwise
     */
    public boolean isSearchBoxDisplayed() {
        return isDisplayed(searchInput);
    }
    
    /**
     * Verify My Account dropdown is displayed
     * @return true if dropdown displayed, false otherwise
     */
    public boolean isMyAccountDropdownDisplayed() {
        return isDisplayed(myAccountDropdown);
    }
    
    /**
     * Verify shopping cart icon is displayed
     * @return true if icon displayed, false otherwise
     */
    public boolean isShoppingCartDisplayed() {
        return isDisplayed(shoppingCartIcon);
    }
    
    /**
     * Verify navigation menu is displayed
     * @return true if menu displayed, false otherwise
     */
    public boolean isNavigationMenuDisplayed() {
        return isDisplayed(navigationMenu);
    }
    
    /**
     * Verify featured products are displayed
     * @return true if featured products displayed, false otherwise
     */
    public boolean areFeaturedProductsDisplayed() {
        return getFeaturedProductCount() > 0;
    }
    
    /**
     * Verify slideshow is displayed
     * @return true if slideshow displayed, false otherwise
     */
    public boolean isSlideshowDisplayed() {
        return isDisplayed(slideshow);
    }
    
    /**
     * Verify currency dropdown is displayed
     * @return true if dropdown displayed, false otherwise
     */
    public boolean isCurrencyDropdownDisplayed() {
        return isDisplayed(currencyDropdown);
    }
    
    /**
     * Get page title
     * @return Page title string
     */
    public String getHomePageTitle() {
        return getPageTitle();
    }
    
    /**
     * Verify current URL is home page
     * @return true if on home page, false otherwise
     */
    public boolean isOnHomePage() {
        String url = getCurrentUrl();
        return url.contains("localhost") && !url.contains("route=");
    }
}
