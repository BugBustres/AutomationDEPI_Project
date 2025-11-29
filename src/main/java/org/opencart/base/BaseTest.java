package org.opencart.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.opencart.pages.LoginPage;
import org.opencart.utils.ConfigReader;
import org.opencart.utils.ErrorReporter;
import org.opencart.utils.LoggerUtil;
import org.opencart.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.time.Duration;

/**
 * BaseTest class provides test lifecycle management and WebDriver initialization.
 * All test classes should extend this class to inherit common test setup.
 * 
 * Features:
 * - Browser initialization and configuration
 * - Automatic login for authenticated test groups
 * - Screenshot capture on test failure
 * - Error reporting
 * - Test logging
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class BaseTest {
    
    protected static WebDriver driver;
    protected static String baseUrl;
    private static boolean isLoggedIn = false;
    
    /**
     * Suite level setup - Initialize WebDriver and create error report
     * Executed once before all tests
     */
    @BeforeSuite(alwaysRun = true)
    public void suiteSetup() {
        LoggerUtil.info(BaseTest.class, "========== STARTING TEST SUITE EXECUTION ==========");
        
        // Create error report header
        ErrorReporter.createReportHeader();
        
        // Initialize WebDriver
        initializeDriver();
        
        // Load base URL
        baseUrl = ConfigReader.getBaseUrl();
        LoggerUtil.info(BaseTest.class, "Base URL loaded: " + baseUrl);
        
        // Configure timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getPageLoadTimeout()));
        
        // Maximize window if configured
        if (ConfigReader.shouldMaximizeWindow()) {
            driver.manage().window().maximize();
            LoggerUtil.info(BaseTest.class, "Browser window maximized");
        }
        
        LoggerUtil.info(BaseTest.class, "Test suite setup completed successfully");
    }
    
    /**
     * Class level setup - Perform automatic login if test class requires authentication
     * Executed before each test class
     */
    @BeforeClass(alwaysRun = true)
    public void classSetup(ITestContext context) {
        String[] groups = context.getCurrentXmlTest().getIncludedGroups().toArray(new String[0]);
        
        // Check if any of the groups require authentication
        boolean requiresAuth = false;
        for (String group : groups) {
            if (group.equals("account") || group.equals("checkout") || group.equals("authenticated")) {
                requiresAuth = true;
                break;
            }
        }
        
        // Perform login if required and not already logged in
        if (requiresAuth && !isLoggedIn) {
            performLogin();
        }
    }
    
    /**
     * Method level setup - Log test start
     * Executed before each test method
     */
    @BeforeMethod(alwaysRun = true)
    public void methodSetup(Method method) {
        String testName = method.getName();
        LoggerUtil.logTestStart(this.getClass(), testName);
        
        // Navigate to base URL before each test
        if (!driver.getCurrentUrl().contains("localhost")) {
            driver.get(baseUrl);
        }
    }
    
    /**
     * Method level teardown - Capture screenshot on failure and log test end
     * Executed after each test method
     */
    @AfterMethod(alwaysRun = true)
    public void methodTeardown(ITestResult result, Method method) {
        String testName = method.getName();
        String className = this.getClass().getSimpleName();
        
        // Capture screenshot and log error if test failed
        if (result.getStatus() == ITestResult.FAILURE) {
            LoggerUtil.error(this.getClass(), "TEST FAILED: " + testName);
            
            String screenshotPath = null;
            if (ConfigReader.isScreenshotEnabled()) {
                screenshotPath = ScreenshotUtil.captureFailureScreenshot(driver, testName);
            }
            
            // Log error to report file
            Throwable exception = result.getThrowable();
            if (exception != null) {
                ErrorReporter.logError(testName, className, exception, screenshotPath);
            } else {
                ErrorReporter.logError(testName, className, "Unknown Error", "Test to pass", "Test failed", screenshotPath);
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            LoggerUtil.info(this.getClass(), "TEST PASSED: " + testName);
        } else if (result.getStatus() == ITestResult.SKIP) {
            LoggerUtil.warn(this.getClass(), "TEST SKIPPED: " + testName);
        }
        
        LoggerUtil.logTestEnd(this.getClass(), testName);
    }
    
    /**
     * Suite level teardown - Quit WebDriver
     * Executed once after all tests
     */
    @AfterSuite(alwaysRun = true)
    public void suiteTeardown() {
        LoggerUtil.info(BaseTest.class, "========== TEST SUITE EXECUTION COMPLETED ==========");
        LoggerUtil.info(BaseTest.class, "Error report generated at: " + ErrorReporter.getReportPath());
        
        if (driver != null) {
            driver.quit();
            LoggerUtil.info(BaseTest.class, "WebDriver quit successfully");
        }
    }
    
    /**
     * Initialize WebDriver based on browser configuration
     */
    private void initializeDriver() {
        String browser = ConfigReader.getBrowser().toLowerCase();
        boolean headless = ConfigReader.isHeadlessMode();
        
        LoggerUtil.info(BaseTest.class, "Initializing " + browser + " driver" + (headless ? " in headless mode" : ""));
        
        try {
            switch (browser) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    if (headless) {
                        chromeOptions.addArguments("--headless");
                    }
                    chromeOptions.addArguments("--disable-notifications");
                    chromeOptions.addArguments("--disable-popup-blocking");
                    chromeOptions.addArguments("--start-maximized");
                    driver = new ChromeDriver(chromeOptions);
                    break;
                    
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    if (headless) {
                        firefoxOptions.addArguments("--headless");
                    }
                    driver = new FirefoxDriver(firefoxOptions);
                    break;
                    
                case "edge":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (headless) {
                        edgeOptions.addArguments("--headless");
                    }
                    driver = new EdgeDriver(edgeOptions);
                    break;
                    
                default:
                    throw new IllegalArgumentException("Unsupported browser: " + browser);
            }
            
            LoggerUtil.info(BaseTest.class, "WebDriver initialized successfully");
        } catch (Exception e) {
            LoggerUtil.fatal(BaseTest.class, "Failed to initialize WebDriver: " + e.getMessage());
            throw new RuntimeException("WebDriver initialization failed", e);
        }
    }
    
    /**
     * Perform automatic login using configured credentials
     */
    private void performLogin() {
        try {
            LoggerUtil.info(BaseTest.class, "Performing automatic login for authenticated tests");
            
            // Navigate to login page
            driver.get(baseUrl + "index.php?route=account/login");
            
            // Create LoginPage instance and perform login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(ConfigReader.getTestEmail(), ConfigReader.getTestPassword());
            
            // Wait a moment for login to complete
            Thread.sleep(2000);
            
            // Check if login was successful
            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("account/account") || currentUrl.contains("route=account")) {
                isLoggedIn = true;
                LoggerUtil.info(BaseTest.class, "Automatic login successful");
            } else {
                LoggerUtil.error(BaseTest.class, "Automatic login may have failed - URL: " + currentUrl);
                // Continue anyway - individual tests will handle failure if needed
            }
        } catch (Exception e) {
            LoggerUtil.error(BaseTest.class, "Error during automatic login", e);
            // Don't fail the suite - let individual tests handle authentication
        }
    }
    
    /**
     * Get WebDriver instance
     * @return WebDriver
     */
    public WebDriver getDriver() {
        return driver;
    }
    
    /**
     * Get base URL
     * @return Base URL string
     */
    public String getBaseUrl() {
        return baseUrl;
    }
    
    /**
     * Navigate to home page
     */
    protected void navigateToHomePage() {
        driver.get(baseUrl);
        LoggerUtil.info(this.getClass(), "Navigated to home page");
    }
}
