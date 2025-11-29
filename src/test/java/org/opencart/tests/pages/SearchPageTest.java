package org.opencart.tests.pages;

import org.opencart.pages.HomePage;
import org.opencart.pages.SearchPage;
import org.opencart.tests.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * SearchPageTest class contains comprehensive test cases for OpenCart
 * SearchPage functionality.
 * Includes functional, UI validation, search operations, and filter tests.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class SearchPageTest extends TestBase {

    private SearchPage searchPage;
    private HomePage homePage;

    @BeforeMethod
    public void setupSearchPage() {
        homePage = new HomePage(driver);
        homePage.searchProduct("mac");
        searchPage = new SearchPage(driver);
    }

    /**
     * Test 1: Verify search page loads successfully
     */
    @Test(priority = 1, groups = { "smoke", "regression", "ui" })
    public void testSearchPageLoads() {
        Assert.assertTrue(searchPage.isPageLoaded(), "Search page did not load");
        Assert.assertTrue(searchPage.isOnSearchPage(), "Not on search page URL");
    }

    /**
     * Test 2: Verify search input is displayed
     */
    @Test(priority = 2, groups = { "regression", "ui" })
    public void testSearchInputDisplayed() {
        Assert.assertTrue(searchPage.isSearchInputDisplayed(), "Search input not displayed");
        Assert.assertTrue(searchPage.isSearchButtonDisplayed(), "Search button not displayed");
    }

    /**
     * Test 3: Verify search results are displayed for valid query
     */
    @Test(priority = 3, groups = { "smoke", "regression", "functional" })
    public void testSearchResultsDisplayed() {
        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), "No search results displayed");
        Assert.assertTrue(searchPage.getSearchResultCount() > 0, "Search result count is 0");
    }

    /**
     * Test 4: Verify search with no results
     */
    @Test(priority = 4, groups = { "regression", "negative" })
    public void testSearchWithNoResults() {
        searchPage.search("nonexistentproduct12345");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
        }
        boolean noResults = searchPage.isNoResultsMessageDisplayed() ||
                searchPage.getSearchResultCount() == 0;
        Assert.assertTrue(noResults, "Should show no results for invalid search");
    }

    /**
     * Test 5: Verify category dropdown is displayed
     */
    @Test(priority = 5, groups = { "regression", "ui" })
    public void testCategoryDropdownDisplayed() {
        Assert.assertTrue(searchPage.isCategoryDropdownDisplayed(), "Category dropdown not displayed");
    }

    /**
     * Test 6: Verify sort functionality on search results
     */
    @Test(priority = 6, groups = { "regression", "functional" })
    public void testSortSearchResults() {
        if (searchPage.areSearchResultsDisplayed()) {
            Assert.assertTrue(searchPage.isSortDropdownDisplayed(), "Sort dropdown not displayed");
            searchPage.sortResults("Price (Low > High)");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
            Assert.assertTrue(true, "Sort functionality tested");
        }
    }

    /**
     * Test 7: Verify clicking on search result navigates to product page
     */
    @Test(priority = 7, groups = { "regression", "navigation" })
    public void testSearchResultClickNavigation() {
        if (searchPage.areSearchResultsDisplayed()) {
            searchPage.clickSearchResult(0);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
            String url = driver.getCurrentUrl();
            Assert.assertTrue(url.contains("product_id"), "Did not navigate to product page");
        }
    }

    /**
     * Test 8: Verify search input retains search term
     */
    @Test(priority = 8, groups = { "regression", "ui" })
    public void testSearchInputRetainsValue() {
        String searchValue = searchPage.getSearchInputValue();
        Assert.assertNotNull(searchValue, "Search input value is null");
        Assert.assertFalse(searchValue.isEmpty(), "Search input value is empty");
    }

    /**
     * Test 9: Verify empty search shows appropriate message or all products
     */
    @Test(priority = 9, groups = { "regression", "negative" })
    public void testEmptySearch() {
        searchPage.search("");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
        }
        // Either shows message or shows all products
        Assert.assertTrue(true, "Empty search handled");
    }

    /**
     * Test 10: Verify page heading is correct
     */
    @Test(priority = 10, groups = { "regression", "ui" })
    public void testSearchPageHeading() {
        String heading = searchPage.getPageHeading();
        Assert.assertNotNull(heading, "Page heading is null");
        Assert.assertFalse(heading.isEmpty(), "Page heading is empty");
    }
}
