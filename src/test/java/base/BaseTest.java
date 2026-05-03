package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import java.lang.reflect.Method;

import com.aventstack.extentreports.*;
import reports.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest {

    public WebDriver driver;
    public ExtentReports extent;
    public ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getReportInstance();
    }

    @BeforeMethod
    public void setup(Method method) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // Create test entry in report
        test = extent.createTest(method.getName());
    }

    @AfterMethod
    public void teardown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());

            // Screenshot
            String path = System.getProperty("user.dir") + "/screenshots/" + result.getName() + ".png";
            ScreenshotUtil.takeScreenshot(driver, result.getName());
            test.addScreenCaptureFromPath(path);
        }

        else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        }

        driver.quit();
    }

    @AfterSuite
    public void tearDownReport() {
        extent.flush();
    }
}