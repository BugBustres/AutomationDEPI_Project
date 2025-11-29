package org.opencart.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtil class handles screenshot capture functionality.
 * Captures screenshots on test failures and saves them with timestamps.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class ScreenshotUtil {
    
    /**
     * Capture screenshot with custom name
     * @param driver WebDriver instance
     * @param screenshotName Name for the screenshot file
     * @return Path to the saved screenshot
     */
    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = screenshotName + "_" + timestamp + ".png";
        String screenshotPath = ConfigReader.getScreenshotPath() + fileName;
        
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(screenshotPath);
            FileUtils.copyFile(source, destination);
            LoggerUtil.info(ScreenshotUtil.class, "Screenshot captured: " + screenshotPath);
            return screenshotPath;
        } catch (IOException e) {
            LoggerUtil.error(ScreenshotUtil.class, "Failed to capture screenshot: " + screenshotName, e);
            return null;
        }
    }
    
    /**
     * Capture screenshot for failed test
     * @param driver WebDriver instance
     * @param testMethodName Name of the failed test method
     * @return Path to the saved screenshot
     */
    public static String captureFailureScreenshot(WebDriver driver, String testMethodName) {
        return captureScreenshot(driver, "FAILED_" + testMethodName);
    }
    
    /**
     * Capture screenshot with automatic naming
     * @param driver WebDriver instance
     * @return Path to the saved screenshot
     */
    public static String captureScreenshot(WebDriver driver) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        return captureScreenshot(driver, "Screenshot_" + timestamp);
    }
    
    /**
     * Get screenshot as Base64 string for embedding in reports
     * @param driver WebDriver instance
     * @return Base64 encoded screenshot string
     */
    public static String getBase64Screenshot(WebDriver driver) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            return ts.getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            LoggerUtil.error(ScreenshotUtil.class, "Failed to capture Base64 screenshot", e);
            return null;
        }
    }
}
