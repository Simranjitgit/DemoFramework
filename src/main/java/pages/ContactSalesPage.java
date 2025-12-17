package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class ContactSalesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookiePopup = By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll");
    private final By fullName = By.name("FullName");
    private final By phoneNumber = By.name("Contact");
    private final By email = By.name("Email");
    private final By country = By.name("Country");
    private final By employees = By.name("NoOfEmployees");
    private final By jobTitle = By.name("JobTitle");
    private final By message = By.name("Comment");
    private final By submitButton = By.name("action_submitForm");

    public ContactSalesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void cookieContactSalesPage() {
        try {
            WebElement popup = wait.until(ExpectedConditions.presenceOfElementLocated(cookiePopup));
            if (popup.isDisplayed()) {
                popup.click();
                wait.until(ExpectedConditions.invisibilityOf(popup));
            }
        } catch (Exception e) {
            // Ignore if cookie popup not present
        }
    }

    public void fillForm(Map<String, String> data) {
        cookieContactSalesPage();
        type(fullName, data.getOrDefault("Full Name", ""));
        type(phoneNumber, data.getOrDefault("Phone Number", ""));
        type(email, data.getOrDefault("Email", ""));
        selectDropdown(country, data.getOrDefault("Country", ""));
        selectDropdown(employees, data.getOrDefault("No Of Employees", ""));
        type(jobTitle, data.getOrDefault("Job Title", ""));
        type(message, data.getOrDefault("Your Message", ""));
    }

    private void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(text);
    }

    private void selectDropdown(By dropdownLocator, String optionValue) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));
        dropdown.click();

        // Extract dropdown name from locator string
        String dropdownName = dropdownLocator.toString().split(": ")[1];

        // Dynamic XPath for dropdown options
        By optionLocator = By.xpath("//select[@name='" + dropdownName + "']/option[@value='" + optionValue.trim() + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();
    }

    public void handleCaptcha() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            // Step 1: Wait for iframe and switch into it
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                    By.xpath("//iframe[contains(@title, 'reCAPTCHA')]")
            ));

            // Step 2: Find the checkbox
            WebElement captchaCheckbox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("div.recaptcha-checkbox-border")
            ));

            // Step 3: Scroll into view
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                    captchaCheckbox
            );
            Thread.sleep(500); // small delay for smooth scrolling

            // Step 4: Click using JS to avoid interception
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", captchaCheckbox);
            System.out.println("CAPTCHA checkbox clicked successfully!");
        } catch (Exception e) {
            System.out.println("Failed to interact with CAPTCHA: " + e.getMessage());
        } finally {
            // Step 5: Always switch back to main page
            driver.switchTo().defaultContent();
        }
    }

    public void submitForm() {
        driver.findElement(submitButton).click();
    }
}
