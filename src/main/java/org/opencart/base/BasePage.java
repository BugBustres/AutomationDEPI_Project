package org.opencart.base;

import org.opencart.utils.LoggerUtil;
import org.opencart.utils.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * BasePage class contains all reusable WebDriver methods for page interactions.
 * All Page Object Model classes should extend this class to inherit common functionality.
 * 
 * Features:
 * - Element finding and interaction methods
 * - Explicit wait utilities
 * - JavaScript executor helpers
 * - Dropdown handling
 * - Common page actions
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class BasePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor jsExecutor;
    
    /**
     * Constructor to initialize WebDriver and utilities
     * @param driver WebDriver instance
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        this.actions = new Actions(driver);
        this.jsExecutor = (JavascriptExecutor) driver;
    }
    
    // ==================== Element Finding Methods ====================
    
    /**
     * Find element by locator
     * @param locator By locator
     * @return WebElement
     */
    protected WebElement find(By locator) {
        try {
            return driver.findElement(locator);
        } catch (NoSuchElementException e) {
            LoggerUtil.error(this.getClass(), "Element not found: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Find all elements matching the locator
     * @param locator By locator
     * @return List of WebElements
     */
    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }
    
    // ==================== Element Interaction Methods ====================
    
    /**
     * Click on element
     * @param locator By locator
     */
    protected void click(By locator) {
        try {
            waitForClickable(locator).click();
            LoggerUtil.info(this.getClass(), "Clicked on element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to click on element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Click on WebElement
     * @param element WebElement
     */
    protected void click(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
            LoggerUtil.info(this.getClass(), "Clicked on element");
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to click on element", e);
            throw e;
        }
    }
    
    /**
     * Set text in input field
     * @param locator By locator
     * @param text Text to enter
     */
    protected void set(By locator, String text) {
        try {
            WebElement element = waitForVisibility(locator);
            element.clear();
            element.sendKeys(text);
            LoggerUtil.info(this.getClass(), "Entered text '" + text + "' in element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to enter text in element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Get text from element
     * @param locator By locator
     * @return Element text
     */
    protected String getText(By locator) {
        try {
            String text = waitForVisibility(locator).getText();
            LoggerUtil.info(this.getClass(), "Got text: " + text);
            return text;
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to get text from element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Get attribute value from element
     * @param locator By locator
     * @param attribute Attribute name
     * @return Attribute value
     */
    protected String getAttribute(By locator, String attribute) {
        try {
            String value = find(locator).getAttribute(attribute);
            LoggerUtil.info(this.getClass(), "Got attribute '" + attribute + "': " + value);
            return value;
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to get attribute: " + attribute, e);
            throw e;
        }
    }
    
    /**
     * Check if element is displayed
     * @param locator By locator
     * @return true if displayed, false otherwise
     */
    protected boolean isDisplayed(By locator) {
        try {
            return find(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    /**
     * Check if element is enabled
     * @param locator By locator
     * @return true if enabled, false otherwise
     */
    protected boolean isEnabled(By locator) {
        try {
            return find(locator).isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    /**
     * Check if element is selected
     * @param locator By locator
     * @return true if selected, false otherwise
     */
    protected boolean isSelected(By locator) {
        try {
            return find(locator).isSelected();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    // ==================== Wait Methods ====================
    
    /**
     * Wait for element to be visible
     * @param locator By locator
     * @return WebElement
     */
    protected WebElement waitForVisibility(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            LoggerUtil.error(this.getClass(), "Element not visible within timeout: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Wait for element to be clickable
     * @param locator By locator
     * @return WebElement
     */
    protected WebElement waitForClickable(By locator) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            LoggerUtil.error(this.getClass(), "Element not clickable within timeout: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Wait for element to be present in DOM
     * @param locator By locator
     * @return WebElement
     */
    protected WebElement waitForPresence(By locator) {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException e) {
            LoggerUtil.error(this.getClass(), "Element not present within timeout: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Wait for element to be invisible
     * @param locator By locator
     */
    protected void waitForInvisibility(By locator) {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            LoggerUtil.error(this.getClass(), "Element still visible after timeout: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Wait for custom condition with custom timeout
     * @param seconds Timeout in seconds
     * @return WebDriverWait instance
     */
    protected WebDriverWait customWait(int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }
    
    // ==================== JavaScript Helper Methods ====================
    
    /**
     * Click element using JavaScript
     * @param locator By locator
     */
    protected void jsClick(By locator) {
        try {
            WebElement element = find(locator);
            jsExecutor.executeScript("arguments[0].click();", element);
            LoggerUtil.info(this.getClass(), "Clicked element using JavaScript: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to JS click element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Scroll to element using JavaScript
     * @param locator By locator
     */
    protected void jsScrollToElement(By locator) {
        try {
            WebElement element = find(locator);
            jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
            LoggerUtil.info(this.getClass(), "Scrolled to element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to scroll to element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Set value using JavaScript
     * @param locator By locator
     * @param value Value to set
     */
    protected void jsSetValue(By locator, String value) {
        try {
            WebElement element = find(locator);
            jsExecutor.executeScript("arguments[0].value='" + value + "';", element);
            LoggerUtil.info(this.getClass(), "Set value using JavaScript: " + value);
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to set value using JavaScript", e);
            throw e;
        }
    }
    
    /**
     * Highlight element for debugging
     * @param locator By locator
     */
    protected void highlightElement(By locator) {
        try {
            WebElement element = find(locator);
            String originalStyle = element.getAttribute("style");
            jsExecutor.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;');", element);
            Thread.sleep(500);
            jsExecutor.executeScript("arguments[0].setAttribute('style', '" + originalStyle + "');", element);
        } catch (Exception e) {
            LoggerUtil.warn(this.getClass(), "Could not highlight element");
        }
    }
    
    // ==================== Dropdown Helper Methods ====================
    
    /**
     * Select dropdown option by visible text
     * @param locator By locator
     * @param text Visible text to select
     */
    protected void selectByText(By locator, String text) {
        try {
            Select select = new Select(find(locator));
            select.selectByVisibleText(text);
            LoggerUtil.info(this.getClass(), "Selected dropdown option by text: " + text);
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to select dropdown option by text: " + text, e);
            throw e;
        }
    }
    
    /**
     * Select dropdown option by value
     * @param locator By locator
     * @param value Value attribute to select
     */
    protected void selectByValue(By locator, String value) {
        try {
            Select select = new Select(find(locator));
            select.selectByValue(value);
            LoggerUtil.info(this.getClass(), "Selected dropdown option by value: " + value);
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to select dropdown option by value: " + value, e);
            throw e;
        }
    }
    
    /**
     * Select dropdown option by index
     * @param locator By locator
     * @param index Index to select
     */
    protected void selectByIndex(By locator, int index) {
        try {
            Select select = new Select(find(locator));
            select.selectByIndex(index);
            LoggerUtil.info(this.getClass(), "Selected dropdown option by index: " + index);
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to select dropdown option by index: " + index, e);
            throw e;
        }
    }
    
    // ==================== Common Action Methods ====================
    
    /**
     * Scroll to element using Actions class
     * @param locator By locator
     */
    protected void scrollToElement(By locator) {
        try {
            WebElement element = find(locator);
            actions.moveToElement(element).perform();
            LoggerUtil.info(this.getClass(), "Scrolled to element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to scroll to element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Hover over element
     * @param locator By locator
     */
    protected void hoverOver(By locator) {
        try {
            WebElement element = find(locator);
            actions.moveToElement(element).perform();
            LoggerUtil.info(this.getClass(), "Hovered over element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to hover over element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Double click on element
     * @param locator By locator
     */
    protected void doubleClick(By locator) {
        try {
            WebElement element = find(locator);
            actions.doubleClick(element).perform();
            LoggerUtil.info(this.getClass(), "Double clicked on element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to double click on element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Right click on element
     * @param locator By locator
     */
    protected void rightClick(By locator) {
        try {
            WebElement element = find(locator);
            actions.contextClick(element).perform();
            LoggerUtil.info(this.getClass(), "Right clicked on element: " + locator.toString());
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to right click on element: " + locator.toString(), e);
            throw e;
        }
    }
    
    /**
     * Get current page URL
     * @return Current URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Get page title
     * @return Page title
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Navigate to URL
     * @param url URL to navigate to
     */
    protected void navigateTo(String url) {
        driver.get(url);
        LoggerUtil.info(this.getClass(), "Navigated to URL: " + url);
    }
    
    /**
     * Refresh the page
     */
    protected void refreshPage() {
        driver.navigate().refresh();
        LoggerUtil.info(this.getClass(), "Page refreshed");
    }
    
    /**
     * Navigate back
     */
    protected void navigateBack() {
        driver.navigate().back();
        LoggerUtil.info(this.getClass(), "Navigated back");
    }
    
    /**
     * Navigate forward
     */
    protected void navigateForward() {
        driver.navigate().forward();
        LoggerUtil.info(this.getClass(), "Navigated forward");
    }
    
    /**
     * Accept alert
     */
    protected void acceptAlert() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            LoggerUtil.info(this.getClass(), "Alert accepted");
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to accept alert", e);
            throw e;
        }
    }
    
    /**
     * Dismiss alert
     */
    protected void dismissAlert() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().dismiss();
            LoggerUtil.info(this.getClass(), "Alert dismissed");
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to dismiss alert", e);
            throw e;
        }
    }
    
    /**
     * Get alert text
     * @return Alert text
     */
    protected String getAlertText() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            String text = driver.switchTo().alert().getText();
            LoggerUtil.info(this.getClass(), "Alert text: " + text);
            return text;
        } catch (Exception e) {
            LoggerUtil.error(this.getClass(), "Failed to get alert text", e);
            throw e;
        }
    }
}
