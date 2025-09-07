package automationexercise.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static String reportPath;

    public static void initReports() {
        if (extent == null) {
            // Create reports directory
            String reportsDir = System.getProperty("user.dir") + "/test-reports";
            new File(reportsDir).mkdirs();
            
            // Create timestamp for unique report names
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            reportPath = reportsDir + "/ExtentReport_" + timestamp + ".html";
            
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("Automation Exercise Test Report");
            spark.config().setReportName("Playwright Test Results");
            
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("Browser", "Chromium");
            extent.setSystemInfo("Test Framework", "TestNG");
            extent.setSystemInfo("Automation Tool", "Playwright");
        }
    }

    public static void createTest(String testName, String description) {
        ExtentTest extentTest = extent.createTest(testName, description);
        test.set(extentTest);
    }

    public static void log(Status status, String message) {
        test.get().log(status, message);
    }

    public static void addScreenshot(String screenshotPath) {
        test.get().addScreenCaptureFromPath(screenshotPath);
    }

    public static void flushReports() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static String getReportPath() {
        return reportPath;
    }
}
