package hooks;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;
import utils.ExtentManager;

public class Hooks extends BaseTest {

    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> scenarioTest = new ThreadLocal<>();

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("=== Starting Scenario: " + scenario.getName() + " ===");

        // 1) Get browser param from TestNG current XmlTest (thread-local)
        String browser = null;
        try {
            if (Reporter.getCurrentTestResult() != null &&
                    Reporter.getCurrentTestResult().getTestContext() != null &&
                    Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest() != null) {

                browser = Reporter.getCurrentTestResult()
                        .getTestContext()
                        .getCurrentXmlTest()
                        .getParameter("browser");
            }
        } catch (Exception e) {
            // ignore and fallback
        }

        // 2) fallback to system property or config or default
        if (browser == null || browser.isEmpty()) {
            browser = System.getProperty("browser");
        }
        if (browser == null || browser.isEmpty()) {
            browser = "chrome";
        }

        System.out.println("🧭 Using browser: " + browser);

        // 3) initialize driver explicitly for this thread/test
        initializeDriver(browser);

        // 4) create extent test node
        ExtentTest test = extent.createTest(scenario.getName() + " [" + browser.toUpperCase() + "]");
        scenarioTest.set(test);
    }

    @After(order = 1)
    public void afterScenario(Scenario scenario) {
        try {
            if (scenario.isFailed() && getDriver() != null) {
                byte[] screenshot = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");

                String base64 = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BASE64);
                scenarioTest.get().addScreenCaptureFromBase64String(base64, "Failure Screenshot");
            }

            if (scenarioTest.get() != null) {
                switch (scenario.getStatus()) {
                    case PASSED:
                        scenarioTest.get().log(Status.PASS, "Scenario Passed");
                        break;
                    case FAILED:
                        scenarioTest.get().log(Status.FAIL, "Scenario Failed");
                        break;
                    case SKIPPED:
                        scenarioTest.get().log(Status.SKIP, "Scenario Skipped");
                        break;
                    default:
                        scenarioTest.get().log(Status.WARNING, "Unexpected Scenario Status");
                        break;
                }
            }
        } finally {
            // quit driver for this thread
            quitDriver();
        }
    }

    @After(order = 0)
    public void flushReports() {
        try {
            extent.flush();
            System.out.println("=== Extent Report Flushed ===");
        } catch (Exception e) {
            System.out.println("Error flushing report: " + e.getMessage());
        }
        ExtentManager.copyLatestReport();
    }

    public static ExtentTest getScenarioTest() {
        return scenarioTest.get();
    }
}
