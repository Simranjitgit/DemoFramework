package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;

@CucumberOptions(
        features = {"src/test/resources/Features"},
        glue = {"stepDefinitions", "hooks"},
        plugin = {"pretty", "html:target/cucumber-report-edge.html"},
        monochrome = true
)
public class TestRunner_Edge extends AbstractTestNGCucumberTests {

    @BeforeTest(alwaysRun = true)
    @Parameters("browser")
    public void setBrowser(@Optional("edge") String browser) {
        System.out.println("🔥 TestRunner_Edge beforeTest param: " + browser);
        System.setProperty("browser", browser);
    }
}
