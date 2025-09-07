@echo off
echo ========================================
echo Automation Exercise - Test Execution
echo ========================================
echo.

echo 1. Cleaning and compiling project...
mvn clean compile test-compile

echo.
echo 2. Running all test cases...
mvn test

echo.
echo 3. Generating Allure report...
mvn allure:report

echo.
echo 4. Starting Allure server...
echo Report will be available at the URL shown below.
echo Press Ctrl+C to stop the server.
mvn allure:serve

pause
