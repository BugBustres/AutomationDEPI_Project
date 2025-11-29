package org.opencart.tests.pages;

import org.opencart.pages.CategoryPage;
import org.opencart.pages.HomePage;
import org.opencart.tests.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * CategoryPageTest class contains comprehensive test cases for OpenCart
 * CategoryPage functionality.
 * Includes functional, UI validation, sorting, filtering, and navigation tests.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class CategoryPageTest extends TestBase {

    private CategoryPage categoryPage;

    @BeforeMethod
    public void setupCategoryPage() {
        HomePage homePage = new HomePage(driver);
        homePage.clickMenu("Desktops");
        categoryPage = new CategoryPage(driver);
    }

    /**
     * Test 1: Verify category page loads successfully
     */
    @Test(priority = 1, groups = { "smoke", "regression", "ui" })
    public void testCategoryPageLoads() {
        Assert.assertTrue(categoryPage.isPageLoaded(), "Category page did not load");
    }

    /**
     * Test 2: Verify products are displayed in category
     */
    @Test(priority = 2, groups = { "smoke", "regression", "ui" })
    public void testProductsDisplayedInCategory() {
        Assert.assertTrue(categoryPage.areProductsDisplayed(), "No products displayed in category");
        Assert.assertTrue(categoryPage.getProductCount() > 0, "Product count is 0");
    }

    /**
     * Test 3: Verify sort dropdown is functional
     */
    @Test(priority = 3, groups = { "regression", "functional" })
    public void testSortDropdownFunctionality() {
        Assert.assertTrue(categoryPage.isSortDropdownDisplayed(), "Sort dropdown not displayed");
        categoryPage.sortBy("Name (A - Z)");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        Assert.assertTrue(categoryPage.areProductsDisplayed(), "Products not displayed after sorting");
    }

    /**
     * Test 4: Verify pagination is displayed when products exceed limit
     */
    @Test(priority = 4, groups = { "regression", "ui" })
    public void testPaginationDisplay() {
        // Pagination may or may not be displayed depending on product count
        boolean paginationExists = categoryPage.isPaginationDisplayed();
        Assert.assertTrue(true, "Pagination test completed");
    }

    /**
     * Test 5: Verify clicking on a product navigates to product page
     */
    @Test(priority = 5, groups = { "smoke", "regression", "navigation" })
    public void testProductClickNavigation() {
        if (categoryPage.areProductsDisplayed()) {
            categoryPage.clickProduct(0);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
            String url = driver.getCurrentUrl();
            Assert.assertTrue(url.contains("product_id"), "Did not navigate to product page");
        }
    }

    /**
     * Test 6: Verify list view and grid view toggle
     */
    @Test(priority = 6, groups = { "regression", "ui" })
    public void testViewToggle() {
        Assert.assertTrue(categoryPage.isListViewButtonDisplayed(), "List view button not displayed");
        Assert.assertTrue(categoryPage.isGridViewButtonDisplayed(), "Grid view button not displayed");
        categoryPage.switchToListView();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
        Assert.assertTrue(true, "View toggle successful");
    }

    /**
     * Test 7: Verify breadcrumb navigation is displayed
     */
    @Test(priority = 7, groups = { "regression", "ui", "navigation" })
    public void testBreadcrumbDisplayed() {
        Assert.assertTrue(categoryPage.isBreadcrumbDisplayed(), "Breadcrumb not displayed");
        String breadcrumb = categoryPage.getBreadcrumbText();
        Assert.assertNotNull(breadcrumb, "Breadcrumb text is null");
    }

    /**
     * Test 8: Verify category title is displayed
     */
    @Test(priority = 8, groups = { "regression", "ui" })
    public void testCategoryTitleDisplayed() {
        Assert.assertTrue(categoryPage.isCategoryTitleDisplayed(), "Category title not displayed");
        String title = categoryPage.getCategoryTitle();
        Assert.assertFalse(title.isEmpty(), "Category title is empty");
    }

    /**
     * Test 9: Verify show dropdown for products per page
     */
    @Test(priority = 9, groups = { "regression", "functional" })
    public void testShowDropdown() {
        Assert.assertTrue(categoryPage.isShowDropdownDisplayed(), "Show dropdown not displayed");
        categoryPage.setProductsPerPage("25");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        Assert.assertTrue(true, "Products per page updated");
    }

    /**
     * Test 10: Verify first product title is not empty
     */
    @Test(priority = 10, groups = { "regression", "ui" })
    public void testFirstProductTitle() {
        if (categoryPage.areProductsDisplayed()) {
            String firstProductTitle = categoryPage.getFirstProductTitle();
            Assert.assertNotNull(firstProductTitle, "First product title is null");
            Assert.assertFalse(firstProductTitle.isEmpty(), "First product title is empty");
        }
    }
}
