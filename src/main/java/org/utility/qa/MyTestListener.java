package org.utility.qa;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.qa.TestBase;

public class MyTestListener implements ITestListener {

	public void onStart(ITestContext context) {
		// Initialize the report before suite execution starts
		ExtentManager.initReport();
	}

	public void onTestStart(ITestResult result) {
		// Create a new test node in the report using the method name
		ExtentManager.createTest(result.getMethod().getMethodName());
		System.out.println("Test started: " + result.getName());
	}

	public void onTestSuccess(ITestResult result) {
		ExtentManager.getTest().pass("Test Passed");
		System.out.println("Test Passed");
	}

	public void onTestFailure(ITestResult result) {
		ExtentManager.getTest().fail(result.getThrowable());
		ExtentManager.getTest().info("Failure Reason: " + result.getThrowable().getMessage());

		System.out.println("Test failed: " + result.getName());

		if (TestBase.driver != null) {
			String path = ScreenshotUtility.captureScreenshot(TestBase.driver, result.getName());

			if (path != null) {
				ExtentManager.getTest().addScreenCaptureFromPath(path);
			}
		} else {
			ExtentManager.getTest().info(
					"Screenshot unavailable: WebDriver instance is null. Check the test teardown or Cucumber Hooks.");
		}
	}

	public void onTestSkipped(ITestResult result) {
		ExtentManager.getTest().skip("Test Skipped: " + result.getThrowable());
		System.out.println("Test skipped: " + result.getName());
	}

	public void onFinish(ITestContext context) {
		// Write all logged data out to the physical HTML report file
		ExtentManager.flushReport();
	}

}