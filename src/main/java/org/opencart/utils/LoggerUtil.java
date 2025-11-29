package org.opencart.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * LoggerUtil class provides centralized logging functionality across the framework.
 * Uses Log4j2 for logging with different log levels.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class LoggerUtil {
    
    private static Logger logger;
    
    /**
     * Get logger instance for a specific class
     * @param clazz Class for which logger is needed
     * @return Logger instance
     */
    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }
    
    /**
     * Log info level message
     * @param clazz Class from which log is being called
     * @param message Message to log
     */
    public static void info(Class<?> clazz, String message) {
        getLogger(clazz).info(message);
    }
    
    /**
     * Log debug level message
     * @param clazz Class from which log is being called
     * @param message Message to log
     */
    public static void debug(Class<?> clazz, String message) {
        getLogger(clazz).debug(message);
    }
    
    /**
     * Log warning level message
     * @param clazz Class from which log is being called
     * @param message Message to log
     */
    public static void warn(Class<?> clazz, String message) {
        getLogger(clazz).warn(message);
    }
    
    /**
     * Log error level message
     * @param clazz Class from which log is being called
     * @param message Message to log
     */
    public static void error(Class<?> clazz, String message) {
        getLogger(clazz).error(message);
    }
    
    /**
     * Log error level message with exception
     * @param clazz Class from which log is being called
     * @param message Message to log
     * @param throwable Exception to log
     */
    public static void error(Class<?> clazz, String message, Throwable throwable) {
        getLogger(clazz).error(message, throwable);
    }
    
    /**
     * Log fatal level message
     * @param clazz Class from which log is being called
     * @param message Message to log
     */
    public static void fatal(Class<?> clazz, String message) {
        getLogger(clazz).fatal(message);
    }
    
    /**
     * Log test step for better readability in logs
     * @param clazz Class from which log is being called
     * @param stepDescription Description of the test step
     */
    public static void logTestStep(Class<?> clazz, String stepDescription) {
        getLogger(clazz).info("========== " + stepDescription + " ==========");
    }
    
    /**
     * Log test start
     * @param clazz Class from which log is being called
     * @param testName Name of the test
     */
    public static void logTestStart(Class<?> clazz, String testName) {
        getLogger(clazz).info("#################### STARTING TEST: " + testName + " ####################");
    }
    
    /**
     * Log test end
     * @param clazz Class from which log is being called
     * @param testName Name of the test
     */
    public static void logTestEnd(Class<?> clazz, String testName) {
        getLogger(clazz).info("#################### COMPLETED TEST: " + testName + " ####################");
    }
}
