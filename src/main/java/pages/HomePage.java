package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By logoClick = By.xpath("//a[@class='oxd-brand']");
    private final By contactSalesButton = By.xpath("//button[@class='footer-btn']");
    private final By cookiePopup = By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickLogo() {
        WebElement logoElement = wait.until(ExpectedConditions.presenceOfElementLocated(logoClick));

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", logoElement);

        // Optional wait for any overlay to disappear
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}

        // Click using JavaScript (bypasses headless click issues)
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoElement);
    }

    public void handleCookiePopupIfPresent() {
        try {
            WebElement popup = wait.until(ExpectedConditions.presenceOfElementLocated(cookiePopup));
            if (popup.isDisplayed()) {
                safeClick(popup);
                wait.until(ExpectedConditions.invisibilityOf(popup));
            }
        } catch (Exception e) {
            // ignore if not present
        }
    }

    private void scrollIntoView(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", element);
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    private void safeClick(WebElement element) {
        try {
            element.click();
        } catch (ElementNotInteractableException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }


    public void clickContactSalesMainButton() {
        handleCookiePopupIfPresent(); // close cookie if needed

        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(contactSalesButton));

        // Scroll into view and wait for stable state
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        wait.until(ExpectedConditions.elementToBeClickable(button));

        // Small pause to let animations finish
        try { Thread.sleep(800); } catch (InterruptedException ignored) {}

        try {
            button.click(); // normal click
            System.out.println("✅ Contact Sales clicked normally");
        } catch (ElementClickInterceptedException e) {
            System.out.println("⚠️ Click intercepted, retrying via JavaScript...");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        }

        // Wait for navigation to contact form
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("FullName")));
            System.out.println("✅ Navigated to Contact Sales page successfully.");
        } catch (TimeoutException e) {
            System.out.println("❌ Contact Sales form did not load in time.");
            throw e;
        }
    }

}
