package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * CategoryPage class represents the OpenCart category/product listing page.
 * Contains all locators and methods related to browsing product categories.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class CategoryPage extends BasePage {

    // ==================== Locators ====================

    private final By categoryTitle = By.cssSelector("h2");
    private final By productGrid = By.id("content");
    private final By productItems = By.cssSelector(".product-layout");
    private final By productTitles = By.cssSelector(".product-thumb h4 a");
    private final By productPrices = By.cssSelector(".price");
    private final By addToCartButtons = By.cssSelector("button[onclick*='cart.add']");
    private final By sortDropdown = By.id("input-sort");
    private final By showDropdown = By.id("input-limit");
    private final By listViewButton = By.id("list-view");
    private final By gridViewButton = By.id("grid-view");
    private final By compareLink = By.id("compare-total");
    private final By breadcrumb = By.cssSelector(".breadcrumb");
    private final By pagination = By.cssSelector(".pagination");
    private final By nextPageLink = By.cssSelector(".pagination > li > a:contains('>')");
    private final By previousPageLink = By.cssSelector(".pagination > li > a:contains('<')");
    private final By emptyCategory = By.cssSelector("p:contains('There are no products')");

    // ==================== Constructor ====================

    public CategoryPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Page Actions ====================

    /**
     * Get category title
     * 
     * @return Category title text
     */
    public String getCategoryTitle() {
        return getText(categoryTitle);
    }

    /**
     * Get list of all products in category
     * 
     * @return List of product WebElements
     */
    public List<WebElement> getProducts() {
        return findAll(productItems);
    }

    /**
     * Get count of products displayed
     * 
     * @return Number of products
     */
    public int getProductCount() {
        return getProducts().size();
    }

    /**
     * Click on a product by index
     * 
     * @param index Product index (0-based)
     */
    public void clickProduct(int index) {
        List<WebElement> products = findAll(productTitles);
        if (index < products.size()) {
            products.get(index).click();
        }
    }

    /**
     * Click on a product by name
     * 
     * @param productName Name of the product
     */
    public void clickProductByName(String productName) {
        By productLink = By.linkText(productName);
        click(productLink);
    }

    /**
     * Add product to cart by index
     * 
     * @param index Product index (0-based)
     */
    public void addProductToCart(int index) {
        List<WebElement> buttons = findAll(addToCartButtons);
        if (index < buttons.size()) {
            buttons.get(index).click();
        }
    }

    /**
     * Sort products by option
     * 
     * @param sortOption Sort option text (e.g., "Name (A - Z)", "Price (Low >
     *                   High)")
     */
    public void sortBy(String sortOption) {
        selectByText(sortDropdown, sortOption);
    }

    /**
     * Change number of products displayed per page
     * 
     * @param limit Number of products (e.g., "25", "50", "75", "100")
     */
    public void setProductsPerPage(String limit) {
        selectByText(showDropdown, limit);
    }

    /**
     * Switch to list view
     */
    public void switchToListView() {
        click(listViewButton);
    }

    /**
     * Switch to grid view
     */
    public void switchToGridView() {
        click(gridViewButton);
    }

    /**
     * Click compare products link
     */
    public void clickCompareLink() {
        click(compareLink);
    }

    /**
     * Navigate to next page
     */
    public void goToNextPage() {
        click(nextPageLink);
    }

    /**
     * Navigate to previous page
     */
    public void goToPreviousPage() {
        click(previousPageLink);
    }

    /**
     * Navigate to specific page number
     * 
     * @param pageNumber Page number to navigate to
     */
    public void goToPage(int pageNumber) {
        By pageLink = By.linkText(String.valueOf(pageNumber));
        click(pageLink);
    }

    // ==================== Validation Methods ====================

    /**
     * Check if category page is loaded
     * 
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(categoryTitle) && isDisplayed(productGrid);
    }

    /**
     * Verify category title is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isCategoryTitleDisplayed() {
        return isDisplayed(categoryTitle);
    }

    /**
     * Verify products are displayed
     * 
     * @return true if products exist, false otherwise
     */
    public boolean areProductsDisplayed() {
        return getProductCount() > 0;
    }

    /**
     * Verify sort dropdown is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isSortDropdownDisplayed() {
        return isDisplayed(sortDropdown);
    }

    /**
     * Verify show dropdown is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isShowDropdownDisplayed() {
        return isDisplayed(showDropdown);
    }

    /**
     * Verify list view button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isListViewButtonDisplayed() {
        return isDisplayed(listViewButton);
    }

    /**
     * Verify grid view button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isGridViewButtonDisplayed() {
        return isDisplayed(gridViewButton);
    }

    /**
     * Verify breadcrumb is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isBreadcrumbDisplayed() {
        return isDisplayed(breadcrumb);
    }

    /**
     * Get breadcrumb text
     * 
     * @return Breadcrumb navigation text
     */
    public String getBreadcrumbText() {
        return getText(breadcrumb);
    }

    /**
     * Verify pagination is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isPaginationDisplayed() {
        return isDisplayed(pagination);
    }

    /**
     * Check if category is empty
     * 
     * @return true if empty, false otherwise
     */
    public boolean isCategoryEmpty() {
        return isDisplayed(emptyCategory);
    }

    /**
     * Get first product title
     * 
     * @return First product title text
     */
    public String getFirstProductTitle() {
        List<WebElement> titles = findAll(productTitles);
        if (!titles.isEmpty()) {
            return titles.get(0).getText();
        }
        return "";
    }

    /**
     * Verify product exists by name
     * 
     * @param productName Product name to verify
     * @return true if product exists, false otherwise
     */
    public boolean isProductDisplayed(String productName) {
        List<WebElement> titles = findAll(productTitles);
        for (WebElement title : titles) {
            if (title.getText().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get compare link text
     * 
     * @return Compare link text with count
     */
    public String getCompareText() {
        return getText(compareLink);
    }
}
