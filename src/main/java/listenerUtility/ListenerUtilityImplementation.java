package listenerUtility;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ListenerUtilityImplementation implements ITestListener, ISuiteListener {

    public ExtentReports report;
    public ExtentTest test;

    // Suite Start
    @Override
    public void onStart(ISuite suite) {

        System.out.println("Report Configuration Started");

        ExtentSparkReporter spark = new ExtentSparkReporter("./ExtentReports/report.html");

        spark.config().setReportName("CRM Automation Report");
        spark.config().setDocumentTitle("Automation Execution Report");

        report = new ExtentReports();
        report.attachReporter(spark);

        report.setSystemInfo("Tester", "Your Name");
        report.setSystemInfo("Environment", "QA");
    }

    // Suite Finish
    @Override
    public void onFinish(ISuite suite) {

        System.out.println("Report Backup Completed");
        report.flush();
    }

    // Test Start
    @Override
    public void onTestStart(ITestResult result) {

        test = report.createTest(result.getMethod().getMethodName());
        System.out.println("=====" + result.getMethod().getMethodName() + "======START==========");
    }

    // Test Success
    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Case Passed");
    }

    // Test Failure
    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, result.getThrowable());

        Object testClass = result.getInstance();
        WebDriver driver = null;

        try {
            Field field = result.getTestClass().getRealClass().getDeclaredField("driver");
            field.setAccessible(true);
            driver = (WebDriver) field.get(testClass);
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (driver != null) {

            String screenshotName = result.getMethod().getMethodName();
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            String path = "./screenshots/" + screenshotName + ".png";
            File dest = new File(path);

            try {
                FileUtils.copyFile(src, dest);
                test.addScreenCaptureFromPath(path);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Test Skipped
    @Override
    public void onTestSkipped(ITestResult result) {

        test.log(Status.SKIP, "Test Case Skipped");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

    }
}
