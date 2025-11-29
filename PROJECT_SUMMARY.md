# OpenCart Selenium TestNG Automation Framework

## 📁 Project Structure

```
TestProject/
├── src/
│   ├── main/
│   │   ├── java/org/opencart/
│   │   │   ├── base/               # Base classes
│   │   │   │   ├── BasePage.java
│   │   │   │   └── BaseTest.java
│   │   │   ├── pages/              # Page Object Model classes (9 pages)
│   │   │   │   ├── HomePage.java
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── RegisterPage.java
│   │   │   │   ├── ProductPage.java
│   │   │   │   ├── CategoryPage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   ├── CheckoutPage.java
│   │   │   │   ├── SearchPage.java
│   │   │   │   └── AccountPage.java
│   │   │   └── utils/              # Utility classes
│   │   │       ├── ConfigReader.java
│   │   │       ├── LoggerUtil.java
│   │   │       ├── ScreenshotUtil.java
│   │   │       └── ErrorReporter.java
│   │   └── resources/
│   │       ├── config.properties   # Configuration file
│   │       └── log4j2.xml          # Logging configuration
│   └── test/
│       └── java/org/opencart/tests/
│           ├── base/
│           │   └── TestBase.java
│           └── pages/              # Test classes (9 test classes, 90 tests total)
│               ├── HomePageTest.java           (10 tests)
│               ├── LoginPageTest.java          (10 tests)
│               ├── RegisterPageTest.java       (10 tests)
│               ├── ProductPageTest.java        (10 tests)
│               ├── CategoryPageTest.java       (10 tests)
│               ├── CartPageTest.java           (10 tests)
│               ├── CheckoutPageTest.java       (10 tests)
│               ├── SearchPageTest.java         (10 tests)
│               └── AccountPageTest.java        (10 tests)
├── logs/                           # Test execution logs
├── screenshots/                    # Failure screenshots
├── pom.xml                         # Maven configuration
├── testng.xml                      # TestNG suite configuration
└── README.md                       # Framework documentation
```

## 📊 Framework Statistics

- **Total Files**: 25 Java files
- **Total Test Cases**: 90 (10 per page)
- **Page Objects**: 9 (all major OpenCart pages)
- **Base Classes**: 2 (BasePage, BaseTest)
- **Utilities**: 4 (Config, Logger, Screenshot, ErrorReporter)
- **Test Groups**: 7 (smoke, regression, ui, functional, navigation, negative, authenticated)

## 🚀 Quick Start

### Prerequisites
1. Java JDK 11+
2. Maven 3.6+
3. OpenCart running on http://localhost:80/

### Installation
```bash
cd TestProject
mvn clean install
```

### Run Tests
```bash
# Run all tests
mvn clean test

# Run smoke tests
mvn clean test -Dgroups=smoke

# Run regression tests
mvn clean test -Dgroups=regression

# Run specific test class
mvn clean test -Dtest=LoginPageTest
```

## 📝 Configuration

Edit `src/main/resources/config.properties`:
```properties
base.url=http://localhost:80/
browser=chrome
test.email=test@example.com
test.password=123456
```

## 📋 Test Coverage

| Page | Test Class | Test Count | Groups |
|------|-----------|------------|--------|
| Home | HomePageTest | 10 | smoke, regression, ui, functional, navigation |
| Login | LoginPageTest | 10 | smoke, regression, ui, functional, negative |
| Register | RegisterPageTest | 10 | smoke, regression, ui, functional, negative |
| Product | ProductPageTest | 10 | smoke, regression, ui, functional, negative |
| Category | CategoryPageTest | 10 | smoke, regression, ui, functional, navigation |
| Cart | CartPageTest | 10 | smoke, regression, ui, functional, navigation |
| Checkout | CheckoutPageTest | 10 | smoke, regression, ui, functional, negative |
| Search | SearchPageTest | 10 | smoke, regression, ui, functional, navigation |
| Account | AccountPageTest | 10 | smoke, regression, ui, authenticated, account |

## ✨ Key Features

- ✅ Page Object Model design pattern
- ✅ 90 comprehensive test cases
- ✅ Automatic login for authenticated tests
- ✅ Parallel execution support
- ✅ Screenshot capture on failure
- ✅ Detailed error reporting
- ✅ Multiple test groups for flexible execution
- ✅ WebDriverManager for automatic driver management
- ✅ Comprehensive logging with Log4j2

## 📊 Reports

After test execution, reports are generated in:
- **TestNG Reports**: `target/surefire-reports/index.html`
- **Error Logs**: `logs/test-results-YYYYMMDD.txt`
- **Screenshots**: `screenshots/FAILED_*.png`
- **Execution Logs**: `logs/automation.log`

## 🔧 Framework Components

### Base Layer
- **BasePage**: 40+ reusable methods for element interactions, waits, JS helpers
- **BaseTest**: Lifecycle management, automatic login, screenshot on failure

### Utilities
- **ConfigReader**: Centralized configuration management
- **LoggerUtil**: Log4j2 integration for comprehensive logging
- **ScreenshotUtil**: Automatic screenshot capture with timestamps
- **ErrorReporter**: Detailed HTML error reports with screenshots

### Page Objects
Each POM class includes:
- Locators (ID > Name > CSS > XPath priority)
- Action methods
- Validation methods
- Navigation methods

## 📖 Documentation

For complete documentation, see [README.md](README.md)

---

**Framework Version**: 1.0  
**Created**: November 2025  
**Author**: QA Automation Team
