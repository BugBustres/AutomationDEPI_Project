package org.opencart.tests.base;

import org.opencart.base.BaseTest;
import org.testng.annotations.BeforeMethod;

/**
 * TestBase class extends BaseTest and provides common test setup.
 * All test classes should extend this class.
 * 
 * @author QA Automation Team
 * @version 1.0
 */
public class TestBase extends BaseTest {

    /**
     * Setup method executed before each test
     */
    @BeforeMethod(alwaysRun = true)
    public void testSetup() {
        // Navigate to base URL
        navigateToHomePage();
    }
}
