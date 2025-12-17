package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;

@CucumberOptions(
        features = {"src/test/resources/Features"},
        glue = {"stepDefinitions", "hooks"},
        plugin = {"pretty", "html:target/cucumber-report-chrome.html"},
        monochrome = true
)
public class TestRunner_Chrome extends AbstractTestNGCucumberTests {

    // OPTIONAL: For clarity, we still set a System property here, but Hooks reads XmlTest param first.
    // You can remove this method if you prefer not to use System props at all.
    @BeforeTest(alwaysRun = true)
    @Parameters("browser")
    public void setBrowser(@Optional("chrome") String browser) {
        System.out.println("🔥 TestRunner_Chrome beforeTest param: " + browser);
        // don't rely on setProperty for correctness; Hooks reads XmlTest param
        System.setProperty("browser", browser);
    }
}
