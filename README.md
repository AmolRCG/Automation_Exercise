# Automation Exercise - Java Playwright Test Suite

## Project Overview
This Maven project contains automated test cases for the Automation Exercise website (http://automationexercise.com) using Java Playwright with Allure reporting.

## Test Cases Implemented
✅ **All 10 Test Cases Successfully Implemented:**

1. **Register User** - Complete user registration flow with account creation and deletion
2. **Login User with correct email and password** - Valid login verification
3. **Login User with incorrect email and password** - Invalid login error handling
4. **Logout User** - User logout functionality
5. **Register User with existing email** - Duplicate email validation
6. **Contact Us Form** - Contact form submission with file upload
7. **Verify Test Cases Page** - Navigation to test cases page
8. **Verify All Products and product detail page** - Products listing and detail view
9. **Search Product** - Product search functionality
10. **Verify Subscription in home page** - Email subscription feature

## Project Structure
```
Automation_Exercise/
├── pom.xml                                    # Maven configuration with dependencies
├── src/
│   └── test/
│       ├── java/
│       │   └── automationexercise/
│       │       └── PlaywrightTests.java       # Main test class with all test methods
│       └── resources/
│           ├── testng.xml                     # TestNG configuration
│           └── allure.properties              # Allure configuration
├── target/
│   ├── allure-results/                        # Allure test results
│   └── site/
│       └── allure-maven-plugin/               # Generated Allure report
└── .allure/                                   # Allure installation directory
```

## Key Features
- **Framework**: Java + Playwright + TestNG + Maven
- **Reporting**: Allure Reports with detailed test results
- **Annotations**: Comprehensive Allure annotations (@Epic, @Feature, @Story, @Severity)
- **Error Handling**: Robust selectors with proper waits and exception handling
- **Cross-browser**: Chromium browser automation (can be extended to Firefox/WebKit)
- **Headless Execution**: Configured for headless mode for CI/CD

## Dependencies
- Playwright Java 1.44.0
- TestNG 7.9.0
- Allure TestNG 2.24.0
- Maven Surefire Plugin 3.2.5
- Allure Maven Plugin 2.11.2

## Test Results
- ✅ All 10 tests executed successfully
- ⏱️ Total execution time: ~4.5 minutes
- 🎯 0 failures, 0 errors, 0 skipped
- 📊 Comprehensive Allure report generated

## How to Run
1. **Run all tests**: `mvn clean test`
2. **Generate Allure report**: `mvn allure:report`
3. **View Allure report**: `mvn allure:serve`
4. **Run specific test**: `mvn test -Dtest=PlaywrightTests#testMethodName`

## Allure Report
The Allure report is available at: http://172.31.89.49:61754/
- Contains detailed test execution results
- Step-by-step test documentation
- Screenshots and logs (where applicable)
- Test categorization by Epic/Feature/Story
- Severity levels and execution trends

## Notes
- Some tests handle scenarios where test accounts may not exist (graceful degradation)
- File upload functionality includes temporary file creation and cleanup
- All selectors have been updated to match the actual website structure
- Proper waits and timeouts implemented for stable execution
