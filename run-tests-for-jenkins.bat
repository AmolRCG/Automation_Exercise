@echo off
echo Starting Automation Exercise Test Execution...

REM Clean previous reports
if exist "target\jenkins-reports" rmdir /s /q "target\jenkins-reports"
if exist "test-reports" rmdir /s /q "test-reports"

REM Run tests and generate reports
echo Running Maven tests...
call mvn clean test

REM Generate Allure report
echo Generating Allure report...
call mvn allure:report

REM Copy all reports to jenkins-reports directory
echo Copying reports to jenkins-reports directory...
if not exist "target\jenkins-reports" mkdir "target\jenkins-reports"

REM Copy Extent Reports
if exist "test-reports" (
    xcopy "test-reports\*" "target\jenkins-reports\extent-reports\" /E /I /Y
)

REM Copy Allure results
if exist "target\allure-results" (
    xcopy "target\allure-results\*" "target\jenkins-reports\allure-results\" /E /I /Y
)

REM Copy Allure report
if exist "target\site\allure-maven-plugin" (
    xcopy "target\site\allure-maven-plugin\*" "target\jenkins-reports\allure-report\" /E /I /Y
)

REM Copy Surefire reports
if exist "target\surefire-reports" (
    xcopy "target\surefire-reports\*" "target\jenkins-reports\surefire-reports\" /E /I /Y
)

echo.
echo Test execution completed!
echo.
echo Reports generated in target\jenkins-reports\:
echo - Extent Reports: target\jenkins-reports\extent-reports\
echo - Allure Results: target\jenkins-reports\allure-results\
echo - Allure Report: target\jenkins-reports\allure-report\
echo - Surefire Reports: target\jenkins-reports\surefire-reports\
echo.
echo For Jenkins integration, use target\jenkins-reports\ as the report directory.
pause
