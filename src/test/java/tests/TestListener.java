package tests;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.DriverManager;
import utils.ScreenshotUtils;

/**
 * Hooks into TestNG's test lifecycle. Whenever ANY test fails, this
 * automatically saves a screenshot into /screenshots - satisfies the
 * assignment's "Screenshots on failure" bonus point without any extra
 * code inside the actual test methods.
 *
 * Registered via testng.xml <listeners> block.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        String testName = result.getMethod().getMethodName();
        String path = ScreenshotUtils.captureScreenshot(driver, testName);
        System.out.println("Test FAILED: " + testName + " | Screenshot saved to: " + path);
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("=== Starting test suite: " + context.getName() + " ===");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("=== Finished test suite: " + context.getName() + " ===");
        System.out.println("Passed: " + context.getPassedTests().size()
                + " | Failed: " + context.getFailedTests().size()
                + " | Skipped: " + context.getSkippedTests().size());
    }
}
