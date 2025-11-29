package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.WebElement;

/**
 * ProductPage class represents the OpenCart product detail page.
 * Contains all locators and methods related to viewing and interacting with
 * products.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class ProductPage extends BasePage {

    // ==================== Locators ====================

    private final By productTitle = By.cssSelector("h1");
    private final By productPrice = By.cssSelector(".price-new, h2");
    private final By productImages = By.cssSelector(".thumbnails img");
    private final By mainImage = By.cssSelector(".thumbnail img");
    private final By quantityInput = By.id("input-quantity");
    private final By addToCartButton = By.id("button-cart");
    private final By addToWishlistButton = By.cssSelector("button[data-original-title='Add to Wish List']");
    private final By compareButton = By.cssSelector("button[data-original-title='Compare this Product']");
    private final By descriptionTab = By.linkText("Description");
    private final By specificationTab = By.linkText("Specification");
    private final By reviewsTab = By.linkText("Reviews (0)");
    private final By productDescription = By.id("tab-description");
    private final By productCode = By.xpath("//li[contains(text(),'Product Code:')]");
    private final By availability = By.xpath("//li[contains(text(),'Availability:')]");
    private final By successMessage = By.cssSelector(".alert-success");
    private final By productOptions = By.cssSelector(".form-group.required");
    private final By reviewName = By.id("input-name");
    private final By reviewText = By.id("input-review");
    private final By reviewRating = By.cssSelector("input[name='rating']");
    private final By reviewButton = By.id("button-review");
    private final By relatedProducts = By.cssSelector(".product-layout");

    // ==================== Constructor ====================

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Page Actions ====================

    /**
     * Get product title
     * 
     * @return Product title text
     */
    public String getProductTitle() {
        return getText(productTitle);
    }

    /**
     * Get product price
     * 
     * @return Product price text
     */
    public String getProductPrice() {
        return getText(productPrice);
    }

    /**
     * Set product quantity
     * 
     * @param quantity Quantity to set
     */
    public void setQuantity(String quantity) {
        find(quantityInput).clear();
        set(quantityInput, quantity);
    }

    /**
     * Increase quantity by 1
     */
    public void increaseQuantity() {
        String currentQty = getAttribute(quantityInput, "value");
        int newQty = Integer.parseInt(currentQty) + 1;
        setQuantity(String.valueOf(newQty));
    }

    /**
     * Click add to cart button
     */
    public void clickAddToCart() {
        click(addToCartButton);
    }

    /**
     * Add product to cart with specified quantity
     * 
     * @param quantity Quantity to add
     */
    public void addToCart(int quantity) {
        setQuantity(String.valueOf(quantity));
        clickAddToCart();
    }

    /**
     * Click add to wishlist button
     */
    public void addToWishlist() {
        click(addToWishlistButton);
    }

    /**
     * Click compare button
     */
    public void addToCompare() {
        click(compareButton);
    }

    /**
     * Click on description tab
     */
    public void clickDescriptionTab() {
        click(descriptionTab);
    }

    /**
     * Click on specification tab
     */
    public void clickSpecificationTab() {
        click(specificationTab);
    }

    /**
     * Click on reviews tab
     */
    public void clickReviewsTab() {
        click(reviewsTab);
    }

    /**
     * Click on product image thumbnail
     * 
     * @param index Index of the thumbnail (0-based)
     */
    public void clickProductImage(int index) {
        List<WebElement> images = findAll(productImages);
        if (index < images.size()) {
            images.get(index).click();
        }
    }

    /**
     * Write a product review
     * 
     * @param name   Reviewer name
     * @param review Review text
     * @param rating Rating (1-5)
     */
    public void writeReview(String name, String review, int rating) {
        clickReviewsTab();
        set(reviewName, name);
        set(reviewText, review);
        By ratingLocator = By.cssSelector("input[name='rating'][value='" + rating + "']");
        click(ratingLocator);
        click(reviewButton);
    }

    // ==================== Validation Methods ====================

    /**
     * Check if product page is loaded
     * 
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(productTitle) && isDisplayed(addToCartButton);
    }

    /**
     * Verify product title is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isProductTitleDisplayed() {
        return isDisplayed(productTitle);
    }

    /**
     * Verify product price is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isProductPriceDisplayed() {
        return isDisplayed(productPrice);
    }

    /**
     * Verify add to cart button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isAddToCartButtonDisplayed() {
        return isDisplayed(addToCartButton);
    }

    /**
     * Verify quantity input is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isQuantityInputDisplayed() {
        return isDisplayed(quantityInput);
    }

    /**
     * Verify product images are displayed
     * 
     * @return true if images displayed, false otherwise
     */
    public boolean areProductImagesDisplayed() {
        return findAll(productImages).size() > 0;
    }

    /**
     * Get success message after adding to cart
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
     * Verify description tab is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isDescriptionTabDisplayed() {
        return isDisplayed(descriptionTab);
    }

    /**
     * Verify specification tab is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isSpecificationTabDisplayed() {
        return isDisplayed(specificationTab);
    }

    /**
     * Verify reviews tab is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isReviewsTabDisplayed() {
        return isDisplayed(reviewsTab);
    }

    /**
     * Get product code
     * 
     * @return Product code text
     */
    public String getProductCode() {
        return getText(productCode);
    }

    /**
     * Get product availability status
     * 
     * @return Availability text
     */
    public String getAvailability() {
        return getText(availability);
    }

    /**
     * Check if product is in stock
     * 
     * @return true if in stock, false otherwise
     */
    public boolean isInStock() {
        String availabilityText = getAvailability();
        return availabilityText.contains("In Stock");
    }

    /**
     * Get current quantity value
     * 
     * @return Quantity as string
     */
    public String getCurrentQuantity() {
        return getAttribute(quantityInput, "value");
    }
}
