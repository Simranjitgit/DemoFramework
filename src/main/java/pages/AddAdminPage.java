package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class AddAdminPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AddAdminPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Locators
    private final By addButton = By.xpath("//button[contains(@class,'oxd-button--secondary') and normalize-space()='Add']");
    private final By formHeader = By.xpath("//h6[text()='Add User']");
    private final By userRoleDropdown = By.xpath("//label[text()='User Role']/following::div[@class='oxd-select-text-input'][1]");
    private final By statusDropdown = By.xpath("//label[text()='Status']/following::div[@class='oxd-select-text-input'][1]");
    private final By employeeNameInput = By.xpath("//input[@placeholder='Type for hints...']");
    private final By usernameField = By.xpath("//label[text()='Username']/following::input[1]");
    private final By passwordField = By.xpath("//label[text()='Password']/following::input[1]");
    private final By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/following::input[1]");
    private final By saveButton = By.xpath("//button[@type='submit']");
    //private final By successMsg = By.xpath("//div[contains(@class,'oxd-toast') and contains(text(),'Successfully')]");

    // Click Add Button
    public void clickAddButton() {
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
        addBtn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(formHeader));
    }

    /**
     * Fill Add Admin Form
     * @param data Excel data as a Map (column header -> value)
     */
    public void fillAddAdminForm(Map<String, String> data) {
        selectDropdown(userRoleDropdown, data.getOrDefault("User Role", ""));
        selectDropdown(statusDropdown, data.getOrDefault("Status", ""));
        enterEmployeeName(data.getOrDefault("Employee Name", ""));
        type(usernameField, data.getOrDefault("Username", ""));
        type(passwordField, data.getOrDefault("Password", ""));
        type(confirmPasswordField, data.getOrDefault("Confirm Password", ""));
    }

    // Dropdown selection
    private void selectDropdown(By dropdownLocator, String value) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));
        dropdown.click();
        By optionLocator = By.xpath("//div[@role='listbox']//span[normalize-space()='" + value + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();
    }

    // Handle autocomplete for Employee Name
    private void enterEmployeeName(String employeeName) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(employeeNameInput));
        input.clear();
        input.sendKeys(employeeName);

        By suggestionLocator = By.xpath("//div[@class='oxd-autocomplete-option']/span");

        // Extra wait: ensure suggestions are actually present (and visible)
        try {
            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(driver1 -> {
                        List<WebElement> list = driver1.findElements(suggestionLocator);
                        return !list.isEmpty() && list.getFirst().isDisplayed();
                    });
        } catch (TimeoutException e) {
            // For debugging in headless mode
            takeDebugScreenshot("no_suggestions_" + employeeName);
            throw new RuntimeException("❌ Suggestions did not appear for employee: " + employeeName);
        }

        // Scroll into view and click the best match
        List<WebElement> suggestions = driver.findElements(suggestionLocator);
        for (WebElement suggestion : suggestions) {
            String text = suggestion.getText().trim();
            if (text.equalsIgnoreCase(employeeName) || text.contains(employeeName)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", suggestion);
                suggestion.click();
                return;
            }
        }

        // Fallback: click the first suggestion
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", suggestions.getFirst());
        suggestions.getFirst().click();
    }

    // Generic text input
    private void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(text);
    }

    // Submit the form
    public void submitForm() {
        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        saveBtn.click();
    }


    private void takeDebugScreenshot(String name) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("screenshots/" + name + ".png");
            dest.getParentFile().mkdirs();
            java.nio.file.Files.copy(screenshot.toPath(), dest.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            System.out.println("📸 Saved debug screenshot: " + dest.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("Screenshot failed: " + e.getMessage());
        }
    }

    /* Verify success message
    public boolean isSuccessMessageDisplayed() {
        try {
            WebElement toastContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg));
            return toastContainer.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }*/
}
