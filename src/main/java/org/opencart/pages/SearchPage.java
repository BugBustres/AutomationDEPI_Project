package org.opencart.pages;

import org.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * SearchPage class represents the OpenCart search results page.
 * Contains all locators and methods related to product search functionality.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class SearchPage extends BasePage {

    // ==================== Locators ====================

    private final By pageHeading = By.cssSelector("h1");
    private final By searchInput = By.id("input-search");
    private final By searchButton = By.id("button-search");
    private final By categoryDropdown = By.name("category_id");
    private final By subcategoryCheckbox = By.name("sub_category");
    private final By searchInDescriptionCheckbox = By.name("description");
    private final By searchResults = By.cssSelector(".product-layout");
    private final By productTitles = By.cssSelector(".product-thumb h4 a");
    private final By noResultsMessage = By.cssSelector("#content p");
    private final By sortDropdown = By.id("input-sort");
    private final By showDropdown = By.id("input-limit");
    private final By listViewButton = By.id("list-view");
    private final By gridViewButton = By.id("grid-view");
    private final By addToCartButtons = By.cssSelector("button[onclick*='cart.add']");
    private final By compareButtons = By.cssSelector("button[data-original-title='Compare this Product']");
    private final By wishlistButtons = By.cssSelector("button[ data-original-title='Add to Wish List']");

    // ==================== Constructor ====================

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Page Actions ====================

    /**
     * Perform a search
     * 
     * @param searchTerm Search query
     */
    public void search(String searchTerm) {
        set(searchInput, searchTerm);
        click(searchButton);
    }

    /**
     * Perform advanced search with category filter
     * 
     * @param searchTerm   Search query
     * @param categoryName Category name
     */
    public void searchWithCategory(String searchTerm, String categoryName) {
        set(searchInput, searchTerm);
        selectByText(categoryDropdown, categoryName);
        click(searchButton);
    }

    /**
     * Perform search in product descriptions
     * 
     * @param searchTerm Search query
     */
    public void searchInDescriptions(String searchTerm) {
        set(searchInput, searchTerm);
        if (!isSelected(searchInDescriptionCheckbox)) {
            click(searchInDescriptionCheckbox);
        }
        click(searchButton);
    }

    /**
     * Enable subcategory search
     */
    public void enableSubcategorySearch() {
        if (!isSelected(subcategoryCheckbox)) {
            click(subcategoryCheckbox);
        }
    }

    /**
     * Get list of search results
     * 
     * @return List of product WebElements
     */
    public List<WebElement> getSearchResults() {
        return findAll(searchResults);
    }

    /**
     * Get count of search results
     * 
     * @return Number of results
     */
    public int getSearchResultCount() {
        return getSearchResults().size();
    }

    /**
     * Click on a search result by index
     * 
     * @param index Result index (0-based)
     */
    public void clickSearchResult(int index) {
        List<WebElement> results = findAll(productTitles);
        if (index < results.size()) {
            results.get(index).click();
        }
    }

    /**
     * Click on a product by name
     * 
     * @param productName Product name
     */
    public void clickProductByName(String productName) {
        By productLink = By.linkText(productName);
        click(productLink);
    }

    /**
     * Add product to cart from search results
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
     * Sort search results
     * 
     * @param sortOption Sort option text
     */
    public void sortResults(String sortOption) {
        selectByText(sortDropdown, sortOption);
    }

    /**
     * Change number of results per page
     * 
     * @param limit Number of products to show
     */
    public void setResultsPerPage(String limit) {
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

    // ==================== Validation Methods ====================

    /**
     * Check if search page is loaded
     * 
     * @return true if loaded, false otherwise
     */
    public boolean isPageLoaded() {
        return isDisplayed(pageHeading) && isDisplayed(searchInput);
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
     * Verify search input is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isSearchInputDisplayed() {
        return isDisplayed(searchInput);
    }

    /**
     * Verify search button is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isSearchButtonDisplayed() {
        return isDisplayed(searchButton);
    }

    /**
     * Verify category dropdown is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isCategoryDropdownDisplayed() {
        return isDisplayed(categoryDropdown);
    }

    /**
     * Verify search results are displayed
     * 
     * @return true if results exist, false otherwise
     */
    public boolean areSearchResultsDisplayed() {
        return getSearchResultCount() > 0;
    }

    /**
     * Check if no results message is displayed
     * 
     * @return true if no results, false otherwise
     */
    public boolean isNoResultsMessageDisplayed() {
        try {
            String message = getText(noResultsMessage);
            return message.contains("no product") || message.contains("0 results");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get no results message text
     * 
     * @return Message text
     */
    public String getNoResultsMessage() {
        return getText(noResultsMessage);
    }

    /**
     * Verify product exists in search results
     * 
     * @param productName Product name to check
     * @return true if product found, false otherwise
     */
    public boolean isProductInResults(String productName) {
        List<WebElement> titles = findAll(productTitles);
        for (WebElement title : titles) {
            if (title.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get first product title from results
     * 
     * @return First product title
     */
    public String getFirstProductTitle() {
        List<WebElement> titles = findAll(productTitles);
        if (!titles.isEmpty()) {
            return titles.get(0).getText();
        }
        return "";
    }

    /**
     * Get search input value
     * 
     * @return Current search term
     */
    public String getSearchInputValue() {
        return getAttribute(searchInput, "value");
    }

    /**
     * Verify current URL is search page
     * 
     * @return true if on search page, false otherwise
     */
    public boolean isOnSearchPage() {
        return getCurrentUrl().contains("route=product/search");
    }

    /**
     * Check if sort dropdown is displayed
     * 
     * @return true if displayed, false otherwise
     */
    public boolean isSortDropdownDisplayed() {
        return isDisplayed(sortDropdown);
    }
}
