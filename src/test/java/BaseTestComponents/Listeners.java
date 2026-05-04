package BaseTestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Resources.Krushak.ExtentReportNG;

public class Listeners extends BaseTest implements ITestListener{
	
	ExtentReports extent = ExtentReportNG.getReportObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal();
	
	// 1. Before all test methods start
    @Override
    public void onStart(ITestContext context) {
    }

    // 2. Before each test method
    @Override
    public void onTestStart(ITestResult result) {
    	test = extent.createTest(result.getMethod().getMethodName());
    	extentTest.set(test);
    }

    // 3. When test passes
    @Override
    public void onTestSuccess(ITestResult result) {
    	extentTest.get().log(Status.PASS, "Test Pass");
    }

    // 4. When test fails
    @Override
    public void onTestFailure(ITestResult result) {
    	extentTest.get().fail(result.getThrowable());
    	
    	try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	
    	String filePath = null;
		try {
			filePath = getScreenShot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
    }

    // 5. When test is skipped
    @Override
    public void onTestSkipped(ITestResult result) {
    }

    // 6. Rare case (partial success)
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    // 7. After all test methods finish
    @Override
    public void onFinish(ITestContext context) {
    	extent.flush();
    }

}
