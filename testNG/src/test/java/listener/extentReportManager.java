package listener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class extentReportManager implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;
    @Override
    public void onStart(ITestContext context) {
        System.out.println("started execution");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("started ");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("skipped");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("success");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("finished execution");
    }
}
