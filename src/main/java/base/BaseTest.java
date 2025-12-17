package base;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class BaseTest {

    private final static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // initializeDriver now requires browser string (explicit - avoids global System props race)
    public static void initializeDriver(String browser) {
        if (driver.get() == null) {

            if (browser == null || browser.isEmpty()) {
                // fallback to config or chrome
                browser = ConfigReader.getProperty("browser");
                if (browser == null || browser.isEmpty()) {
                    browser = "chrome";
                }
            }

            String headlessProp = ConfigReader.getProperty("headless");
            boolean isHeadless = headlessProp != null && headlessProp.equalsIgnoreCase("true");

            WebDriver webDriver;

            switch (browser.toLowerCase()) {
                case "edge":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (isHeadless) edgeOptions.addArguments("--headless=new");
                    webDriver = new EdgeDriver(edgeOptions);
                    break;

                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    if (isHeadless) firefoxOptions.addArguments("--headless");
                    webDriver = new FirefoxDriver(firefoxOptions);
                    break;

                default:
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    if (isHeadless) {
                        chromeOptions.addArguments("--headless=new", "--window-size=1920,1080",
                                "--disable-gpu", "--no-sandbox", "--disable-dev-shm-usage");
                    }
                    webDriver = new ChromeDriver(chromeOptions);
            }

            System.out.println("🚀 Launching " + browser.toUpperCase() + " browser (" + (isHeadless ? "HEADLESS" : "NORMAL") + ")");

            driver.set(webDriver);

            long timeout = 10L;
            try {
                String timeoutProp = ConfigReader.getProperty("timeout");
                if (timeoutProp != null && !timeoutProp.isEmpty()) {
                    timeout = Long.parseLong(timeoutProp);
                }
            } catch (NumberFormatException ignored) {
            }

            getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
            getDriver().manage().window().maximize();
            getDriver().get(getBaseUrl());
        } else {
            System.out.println("Browser already launched by Hooks");
        }
    }

    public static String getBaseUrl() {
        String baseUrl = ConfigReader.getProperty("base.url");
        return (baseUrl == null || baseUrl.isEmpty()) ? "about:blank" : baseUrl;
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            try {
                driver.get().quit();
            } catch (Exception ignored) {
            }
            driver.remove();
        }
    }
}
