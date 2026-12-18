package com.hospital.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.hospital.base.DriverFactory;
import com.hospital.utils.ScreenshotUtil;
import com.hospital.reports.ExtentReportManager;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentReportManager.getInstance();

    ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed Successfully");

    }

    @Override
    public void onTestFailure(ITestResult result) {

        // Mark test as failed
        test.get().fail(result.getThrowable());

        // Check browser availability
        if (DriverFactory.getDriver() != null) {

            // Capture screenshot
            String screenshot = ScreenshotUtil.captureScreenshot(
                    DriverFactory.getDriver(),
                    result.getMethod().getMethodName()
            );

            // Attach screenshot to Extent Report
            if (screenshot != null) {

                try {

                    test.get().addScreenCaptureFromPath(screenshot);

                    test.get().info("Screenshot attached successfully");

                } catch (Exception e) {

                    test.get().warning(
                            "Unable to attach screenshot: " + e.getMessage()
                    );

                }

            } else {

                test.get().warning("Screenshot could not be captured");

            }

        } else {

            test.get().warning("Browser driver is not available");

        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.get().skip("Test Skipped");

    }

    @Override
    public void onFinish(org.testng.ITestContext context) {

        extent.flush();

    }
}
