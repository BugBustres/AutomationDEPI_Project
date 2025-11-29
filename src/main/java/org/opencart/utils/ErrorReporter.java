package org.opencart.utils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ErrorReporter class handles logging of test failures to a consolidated error report file.
 * Generates detailed error logs with test information, error details, and screenshot paths.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class ErrorReporter {
    
    private static final String LOG_FILE_PATH = ConfigReader.getLogPath() + "test-results-" + 
                                                new SimpleDateFormat("yyyyMMdd").format(new Date()) + ".txt";
    
    /**
     * Log test failure details to the error report file
     * @param testName Name of the failed test
     * @param pageName Name of the page where failure occurred
     * @param errorType Type of error (assertion, exception, etc.)
     * @param expected Expected result/value
     * @param actual Actual result/value
     * @param screenshotPath Path to the failure screenshot
     */
    public static synchronized void logError(String testName, String pageName, String errorType, 
                                            String expected, String actual, String screenshotPath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE_PATH, true))) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            
            writer.write("================================================================================");
            writer.newLine();
            writer.write("TIMESTAMP: " + timestamp);
            writer.newLine();
            writer.write("TEST NAME: " + testName);
            writer.newLine();
            writer.write("PAGE NAME: " + pageName);
            writer.newLine();
            writer.write("ERROR TYPE: " + errorType);
            writer.newLine();
            writer.write("EXPECTED: " + (expected != null ? expected : "N/A"));
            writer.newLine();
            writer.write("ACTUAL: " + (actual != null ? actual : "N/A"));
            writer.newLine();
            writer.write("SCREENSHOT: " + (screenshotPath != null ? screenshotPath : "Not captured"));
            writer.newLine();
            writer.write("================================================================================");
            writer.newLine();
            writer.newLine();
            
            LoggerUtil.info(ErrorReporter.class, "Error logged to report: " + testName);
        } catch (IOException e) {
            LoggerUtil.error(ErrorReporter.class, "Failed to write error to report file", e);
        }
    }
    
    /**
     * Log test failure with exception details
     * @param testName Name of the failed test
     * @param pageName Name of the page where failure occurred
     * @param exception Exception that caused the failure
     * @param screenshotPath Path to the failure screenshot
     */
    public static void logError(String testName, String pageName, Throwable exception, String screenshotPath) {
        String errorType = exception.getClass().getSimpleName();
        String errorMessage = exception.getMessage() != null ? exception.getMessage() : "No message available";
        logError(testName, pageName, errorType, "No exception", errorMessage, screenshotPath);
    }
    
    /**
     * Log assertion failure details
     * @param testName Name of the failed test
     * @param pageName Name of the page where failure occurred
     * @param assertionMessage Assertion failure message
     * @param screenshotPath Path to the failure screenshot
     */
    public static void logAssertionFailure(String testName, String pageName, String assertionMessage, String screenshotPath) {
        logError(testName, pageName, "AssertionError", "Assertion to pass", assertionMessage, screenshotPath);
    }
    
    /**
     * Create header in the error report file
     */
    public static synchronized void createReportHeader() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE_PATH, false))) {
            writer.write("################################################################################");
            writer.newLine();
            writer.write("#                   OPENCART AUTOMATION TEST ERROR REPORT                      #");
            writer.newLine();
            writer.write("#                   Generated: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "                          #");
            writer.newLine();
            writer.write("################################################################################");
            writer.newLine();
            writer.newLine();
        } catch (IOException e) {
            LoggerUtil.error(ErrorReporter.class, "Failed to create report header", e);
        }
    }
    
    /**
     * Get the error report file path
     * @return Path to the error report file
     */
    public static String getReportPath() {
        return LOG_FILE_PATH;
    }
}
