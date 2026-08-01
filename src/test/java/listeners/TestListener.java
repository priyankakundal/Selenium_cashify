package listeners;

import com.aventstack.extentreports.Status;

import com.aventstack.extentreports.ExtentTest;

import com.aventstack.extentreports.ExtentReports;

import org.testng.ITestListener;

import org.testng.ITestResult;

import util.ExtentManager;

import util.ScreenshotUtil;

import driver.DriverFactory;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getExtent();

    ExtentTest test;

    @Override

    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());

    }

    @Override

    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Passed");

    }

    @Override

    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        String path = ScreenshotUtil.captureScreenshot(

                DriverFactory.getDriver(),

                result.getMethod().getMethodName());

        test.addScreenCaptureFromPath(path);

    }

    @Override

    public void onTestSkipped(ITestResult result) {

        test.log(Status.SKIP, "Test Skipped");

    }
}