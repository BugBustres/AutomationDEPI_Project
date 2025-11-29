# OpenCart Selenium TestNG Automation Framework

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![Selenium](https://img.shields.io/badge/Selenium-4.16.1-green.svg)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.8.0-red.svg)](https://testng.org/)
[![Maven]( https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)

A comprehensive automation testing framework for OpenCart e-commerce application built with Selenium WebDriver, TestNG, and Maven following the Page Object Model (POM) design pattern.

## 📋 Table of Contents
- [Features](#features)
- [Framework Architecture](#framework-architecture)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Execution](#execution)
- [Test Reports](#test-reports)
- [Project Structure](#project-structure)

## ✨ Features

- **Page Object Model (POM)** design pattern for maintainability
- **90 comprehensive test cases** across 9 page objects
- **Automatic login** for authenticated test scenarios
- **Parallel execution** with TestNG
- **Screenshot capture** on test failures
- **Detailed error reporting** with consolidated logs
- **Multiple test groups**: smoke, regression, ui, functional, navigation, negative, authenticated
- **WebDriverManager** for automatic driver management
- **Configurable** via properties file
- **Log4j2** integration for logging

## 🏗️ Framework Architecture

The framework follows a layered architecture:

```
src/
├── main/java/org/opencart/
│   ├── base/              # BasePage & BaseTest classes
│   ├── pages/             # Page Object Model classes (9 pages)
│   └── utils/             # Utility classes (Config, Logger, Screenshot, ErrorReporter)
├── test/java/org/opencart/tests/
│   ├── base/              # TestBase class
│   └── pages/             # Test classes (9 test classes, 10 tests each)
└── main/resources/        # Configuration files
```

### Page Objects
1. **HomePage** - Home page navigation and featured products
2. **LoginPage** - User authentication
3. **RegisterPage** - New user registration
4. **ProductPage** - Product details and add to cart
5. **CategoryPage** - Category browsing and filtering
6. **CartPage** - Shopping cart management
7. **CheckoutPage** - Checkout process
8. **SearchPage** - Product search functionality
9. **AccountPage** - User account management

## 📦 Prerequisites

- **Java JDK**: 11 or higher
- **Maven**: 3.6 or higher
- **OpenCart**: Running locally on http://localhost:80/
- **Browser**: Chrome (default), Firefox, or Edge
- **Test Account**: Valid credentials configured in config.properties

## 🚀 Installation

1. **Clone or navigate to the project directory:**
   ```bash
   cd C:\Users\Office\Downloads\project\opencart-master
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Verify installation:**
   ```bash
   mvn compile
   ```

## ⚙️ Configuration

Edit `src/main/resources/config.properties` to configure the framework:

```properties
# Application URL
base.url=http://localhost:80/

# Browser Configuration
browser=chrome

# Test Credentials
test.email=test@example.com
test.password=123456

# Wait Times
implicit.wait=10
explicit.wait=20

# Screenshot & Logging
screenshot.enabled=true
log.enabled=true
```

## 🎯 Execution

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Groups

**Smoke Tests** (Critical path):
```bash
mvn clean test -Dgroups=smoke
```

**Regression Tests** (All tests):
```bash
mvn clean test -Dgroups=regression
```

**UI Validation Tests**:
```bash
mvn clean test -Dgroups=ui
```

**Functional Tests**:
```bash
mvn clean test -Dgroups=functional
```

**Navigation Tests**:
```bash
mvn clean test -Dgroups=navigation
```

**Negative Tests**:
```bash
mvn clean test -Dgroups=negative
```

**Authenticated Tests**:
```bash
mvn clean test -Dgroups=authenticated
```

### Run Specific Test Class
```bash
mvn clean test -Dtest=LoginPageTest
mvn clean test -Dtest=HomePageTest
mvn clean test -Dtest=CartPageTest
```

### Run Single Test Method
```bash
mvn clean test -Dtest=LoginPageTest#testSuccessfulLogin
```

### Run Using TestNG XML
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

## 📊 Test Reports

After execution, test reports are generated in multiple locations:

### TestNG Reports
- **HTML Report**: `target/surefire-reports/index.html`
- **XML Report**: `target/surefire-reports/testng-results.xml`

### Error Reports
- **Consolidated Error Log**: `logs/test-results-YYYYMMDD.txt`
  - Test name
  - Page name
  - Error type
  - Expected vs Actual results
  - Screenshot path

### Screenshots
- **Location**: `screenshots/`
- **Format**: `FAILED_<TestMethodName>_<Timestamp>.png`

### Logs
- **Location**: `logs/automation.log`
- **Format**: Timestamped with log levels (INFO, DEBUG, ERROR)

## 📁 Project Structure

```
opencart-master/
├── pom.xml                          # Maven configuration
├── testng.xml                       # TestNG suite configuration
├── src/
│   ├── main/
│   │   ├── java/org/opencart/
│   │   │   ├── base/
│   │   │   │   ├── BasePage.java           # Base page with reusable methods
│   │   │   │   └── BaseTest.java           # Base test with lifecycle management
│   │   │   ├── pages/
│   │   │   │   ├── HomePage.java
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── RegisterPage.java
│   │   │   │   ├── ProductPage.java
│   │   │   │   ├── CategoryPage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   ├── CheckoutPage.java
│   │   │   │   ├── SearchPage.java
│   │   │   │   └── AccountPage.java
│   │   │   └── utils/
│   │   │       ├── ConfigReader.java       # Properties file reader
│   │   │       ├── LoggerUtil.java         # Logging utility
│   │   │       ├── ScreenshotUtil.java     # Screenshot capture
│   │   │       └── ErrorReporter.java      # Error logging
│   │   └── resources/
│   │       ├── config.properties           # Configuration
│   │       └── log4j2.xml                  # Logging configuration
│   └── test/
│       └── java/org/opencart/tests/
│           ├── base/
│           │   └── TestBase.java           # Test base class
│           └── pages/
│               ├── HomePageTest.java       # 10 tests
│               ├── LoginPageTest.java      # 10 tests
│               ├── RegisterPageTest.java   # 10 tests
│               ├── ProductPageTest.java    # 10 tests
│               ├── CategoryPageTest.java   # 10 tests
│               ├── CartPageTest.java       # 10 tests
│               ├── CheckoutPageTest.java   # 10 tests
│               ├── SearchPageTest.java     # 10 tests
│               └── AccountPageTest.java    # 10 tests
├── logs/                            # Test logs
├── screenshots/                      # Failure screenshots
└── target/                          # Maven build output
```

## 📈 Test Coverage

| Page | Tests | Groups |
|------|-------|--------|
| HomePage | 10 | smoke, regression, ui, functional, navigation |
| LoginPage | 10 | smoke, regression, ui, functional, negative |
| RegisterPage | 10 | smoke, regression, ui, functional, negative, validation |
| ProductPage | 10 | smoke, regression, ui, functional, negative |
| CategoryPage | 10 | smoke, regression, ui, functional, navigation |
| CartPage | 10 | smoke, regression, ui, functional, navigation |
| CheckoutPage | 10 | smoke, regression, ui, functional, negative, validation |
| SearchPage | 10 | smoke, regression, ui, functional, negative, navigation |
| AccountPage | 10 | smoke, regression, ui, functional, navigation, account, authenticated |
| **Total** | **90** | **7 groups** |

## 🔧 Troubleshooting

### Common Issues

1. **OpenCart Not Running**
   - Ensure OpenCart is running on http://localhost:80/
   - Check Docker containers or local server

2. **Invalid Credentials**
   - Update `test.email` and `test.password` in config.properties
   - Create test account if needed

3. **Browser Driver Issues**
   - WebDriverManager handles drivers automatically
   - Check internet connection for driver download

4. **Tests Failing**
   - Check logs in `logs/automation.log`
   - Review screenshots in `screenshots/`
   - Check error report in `logs/test-results-YYYYMMDD.txt`

## 👥 Authors

**QA Automation Team**
- Senior QA Automation Architect
- Version 1.0

## 📄 License

This project is created for testing purposes.

## 🤝 Contributing

1. Follow the existing code structure
2. Add comprehensive tests for new pages
3. Update documentation
4. Follow POM design pattern
5. Use meaningful locator strategies (ID > Name > CSS > XPath)

---

**Happy Testing! 🚀**
