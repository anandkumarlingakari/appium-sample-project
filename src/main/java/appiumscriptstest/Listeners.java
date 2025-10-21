package appiumscriptstest;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.appium.java_client.AppiumDriver;

public class Listeners extends Utility_inform_page implements ITestListener {

	public static com.aventstack.extentreports.ExtentReports extent = ExtentReports.setUpReport();
	public ExtentTest test;
	private AppiumDriver driver;

	@Override
	public void onStart(ITestContext context) {
		test = extent.createTest("Test Suite:" + context.getName());
	}

	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName(), "Test Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "Test passed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "Test Skipped");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		if (driver == null) {
			driver = (AppiumDriver) result.getTestContext().getAttribute("driver");
		}
		if (driver != null) {
			try {
				String screenshotpath = getScreenshotPath(result.getName(), driver);
				test.fail(result.getName() + "failed").addScreenCaptureFromPath(screenshotpath);

			} catch (IOException e) {

				e.printStackTrace();
			}
		} else {
			System.out.println("Driver is not initialized,cannot capture the screenshot");
		}
		System.out.println("Test Failed" + result.getName());

		test.log(Status.FAIL, "Test is Failed");
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

}
