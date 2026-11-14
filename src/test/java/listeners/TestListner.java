package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ExtentManager;

public class TestListner implements ITestListener {
    ExtentReports extent = ExtentManager.getInstance();
    static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public void onTestStart(ITestResult r) {
        test.set(extent.createTest(r.getName()));
    }
    public void onTestSuccess(ITestResult r) {
        test.get().pass("Test passed");
    }
    public void onTestFailure(ITestResult r) {
        test.get().fail(r.getThrowable());
        // attach screenshot here
    }
    public void onTestSkipped(ITestResult r) {
        test.get().skip("Test skipped");
    }
    public void onFinish(ITestContext c) {
        extent.flush();
    }
}