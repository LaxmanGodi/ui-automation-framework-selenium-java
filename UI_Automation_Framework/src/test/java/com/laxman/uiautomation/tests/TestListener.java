package com.laxman.uiautomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.laxman.uiautomation.base.DriverFactory;
import com.laxman.uiautomation.utils.ExtentManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class TestListener implements ITestListener {

    private static final ConcurrentMap<Long, ExtentTest> tests = new ConcurrentHashMap<>();
    private static ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {
        extent = ExtentManager.getExtent();
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();

        ExtentTest test = extent.createTest(testName, description);
        tests.put(Thread.currentThread().getId(), test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getTest().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = getTest();
        test.log(Status.FAIL, "Test failed: " + result.getThrowable());

        // Attach screenshot
        try {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            test.addScreenCaptureFromBase64String(
                    java.util.Base64.getEncoder().encodeToString(screenshot),
                    "Failure screenshot");
        } catch (Exception e) {
            test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String skipCause = result.getSkipCausedBy()
                .stream()
                .findFirst()
                .map(m -> m.getMethodName())
                .orElse("Unknown reason");

        getTest().log(Status.SKIP, "Test skipped: " + skipCause);
    }
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // not used
    }

    private ExtentTest getTest() {
        return tests.get(Thread.currentThread().getId());
    }
}

//onStart/onFinish create and flush one report per suite.

//onTestStart creates one Extent test node per TestNG test method.

//onTestFailure attaches a screenshot from the current driver.

//ConcurrentMap keeps ExtentTest per thread, so parallel runs are safe.