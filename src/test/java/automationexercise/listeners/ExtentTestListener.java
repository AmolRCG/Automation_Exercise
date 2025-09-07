package automationexercise.listeners;

import automationexercise.utils.ExtentManager;
import com.aventstack.extentreports.Status;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        ExtentManager.createTest(testName, description != null ? description : testName);
        ExtentManager.log(Status.INFO, "Test started: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.log(Status.PASS, "Test passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentManager.log(Status.FAIL, "Test failed: " + result.getMethod().getMethodName());
        ExtentManager.log(Status.FAIL, "Failure reason: " + result.getThrowable().getMessage());
        
        // Add screenshot on failure if available
        try {
            String screenshotPath = captureScreenshot(result.getMethod().getMethodName());
            if (screenshotPath != null) {
                ExtentManager.addScreenshot(screenshotPath);
            }
        } catch (Exception e) {
            ExtentManager.log(Status.WARNING, "Could not capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.log(Status.SKIP, "Test skipped: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            ExtentManager.log(Status.SKIP, "Skip reason: " + result.getThrowable().getMessage());
        }
    }

    private String captureScreenshot(String testName) {
        // This method can be enhanced to capture screenshots from Playwright
        // For now, we'll return null as screenshots are handled in test methods
        return null;
    }
}
