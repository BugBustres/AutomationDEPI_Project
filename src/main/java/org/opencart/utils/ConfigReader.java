package org.opencart.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader utility class to read configuration properties from config.properties file.
 * Provides centralized access to all framework configuration settings.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class ConfigReader {
    
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";
    
    /**
     * Static block to load properties file when class is first loaded
     */
    static {
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH);
            properties = new Properties();
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file from: " + CONFIG_FILE_PATH);
        }
    }
    
    /**
     * Get property value by key
     * @param key Property key
     * @return Property value as String
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value.trim();
    }
    
    /**
     * Get base URL of the application
     * @return Base URL
     */
    public static String getBaseUrl() {
        return getProperty("base.url");
    }
    
    /**
     * Get browser type
     * @return Browser name (chrome, firefox, edge)
     */
    public static String getBrowser() {
        return getProperty("browser");
    }
    
    /**
     * Get implicit wait time
     * @return Implicit wait in seconds
     */
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }
    
    /**
     * Get explicit wait time
     * @return Explicit wait in seconds
     */
    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }
    
    /**
     * Get page load timeout
     * @return Page load timeout in seconds
     */
    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }
    
    /**
     * Get test email for login
     * @return Test email address
     */
    public static String getTestEmail() {
        return getProperty("test.email");
    }
    
    /**
     * Get test password for login
     * @return Test password
     */
    public static String getTestPassword() {
        return getProperty("test.password");
    }
    
    /**
     * Check if screenshot is enabled
     * @return true if enabled, false otherwise
     */
    public static boolean isScreenshotEnabled() {
        return Boolean.parseBoolean(getProperty("screenshot.enabled"));
    }
    
    /**
     * Get screenshot storage path
     * @return Screenshot directory path
     */
    public static String getScreenshotPath() {
        return getProperty("screenshot.path");
    }
    
    /**
     * Check if logging is enabled
     * @return true if enabled, false otherwise
     */
    public static boolean isLogEnabled() {
        return Boolean.parseBoolean(getProperty("log.enabled"));
    }
    
    /**
     * Get log level
     * @return Log level (INFO, DEBUG, ERROR, etc.)
     */
    public static String getLogLevel() {
        return getProperty("log.level");
    }
    
    /**
     * Get log storage path
     * @return Log directory path
     */
    public static String getLogPath() {
        return getProperty("log.path");
    }
    
    /**
     * Check if headless mode is enabled
     * @return true if headless, false otherwise
     */
    public static boolean isHeadlessMode() {
        return Boolean.parseBoolean(getProperty("headless.mode"));
    }
    
    /**
     * Check if window should be maximized
     * @return true if maximize enabled, false otherwise
     */
    public static boolean shouldMaximizeWindow() {
        return Boolean.parseBoolean(getProperty("maximize.window"));
    }
}
