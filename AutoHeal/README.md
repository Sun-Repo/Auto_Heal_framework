# Mobile Automation Framework

A lightweight Java mobile automation framework using **Appium**, **Cucumber BDD**, and **TestNG** for testing mobile grocery app workflows. Features intelligent auto-healer for resilient element locators.

## Quick Start

```bash
# 1. Build and prepare
mvn clean install

# 2. Start Appium Server
appium --address 127.0.0.1 --port 4723

# 3. Start Android Emulator
emulator -avd Pixel_10_Pro -gpu swiftshader_indirect

# 4. Run Tests
mvn test
```

## Generate Test Reports

```bash
# Generate Allure HTML Report
mvn allure:report

# Serve report locally
mvn allure:serve
```

## Configuration

Update `src/test/resources/config.properties`:
- `android.app.package`: Grocery app package name
- `android.app.activity`: App entry activity
- `android.app.path`: Path to APK file (optional if app is pre-installed)

## Framework Structure

```
src/main/java/com/autoheal/mobile/
├── BaseTest.java           # Appium driver setup & teardown
├── ElementUtils.java       # Auto-heal element locator
└── pages/                  # Page Object Model classes
    ├── LoginPage.java
    ├── HomePage.java
    └── CartPage.java

src/test/java/com/autoheal/mobile/
├── TestRunner.java         # Cucumber + TestNG runner
└── steps/
    └── PlaceOrderSteps.java# BDD step definitions

src/test/resources/
├── features/
│   └── PlaceOrder.feature  # Cucumber scenarios
└── config.properties       # Configuration values
```

## Core Features

- **Auto-Heal**: Intelligent fallback to alternative locators on element not found
- **BDD Testing**: Gherkin-based test scenarios via Cucumber
- **Page Objects**: Maintainable UI interaction layer
- **Allure Reports**: Detailed test execution reports with screenshots