package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.Map;

public class RecruitmentPage {

    WebDriver driver;
    WebDriverWait wait;


    By firstName = By.name("firstName");
    By middleName = By.name("middleName");
    By lastName = By.name("lastName");
    By vacancy = By.xpath("//div[contains(@class,'oxd-select-text-input') and normalize-space()='-- Select --']");
    By email = By.xpath("(//input[@placeholder='Type here'])[1]");
    By contactNumber = By.xpath("(//input[@placeholder='Type here'])[2]");
    By keywords = By.xpath("//input[contains(@placeholder,'comma seperated words')]");
    By calendar = By.xpath("//input[@placeholder='yyyy-dd-mm' and contains(@class, 'oxd-input--active')]");
    By notes = By.xpath("//textarea[@placeholder='Type here']");
    By checkbox = By.xpath("//i[contains(@class,'oxd-checkbox-input-icon')]");
    By submitButton = By.cssSelector("button[type='submit']");
    By cancelButton = By.xpath("//button[@type='button' and text()='Cancel']");
    By uploadInput = By.cssSelector("input[type='file'].oxd-file-input"); // ✅ correct locator

    public RecruitmentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    }

    public void clickAddRecruitment() {
        WebElement AddButton = driver.findElement(By.xpath("//button[i[contains(@class,'bi-plus')]]"));
        AddButton.click();
    }

    public void AddCandidate(Map<String, String> data) throws InterruptedException {
        type(firstName, data.getOrDefault("First Name", ""));
        type(middleName, data.getOrDefault("Middle Name", ""));

        type(lastName, data.getOrDefault("Last Name", ""));

        selectDropdown(vacancy, data.getOrDefault("Vacancy", ""));

        type(email, data.getOrDefault("Email", ""));

        type(contactNumber, data.getOrDefault("Contact Number", ""));
        Thread.sleep(2000);
        resumeUpload(data.getOrDefault("Resume Path", ""));

        setDate(calendar, data.getOrDefault("Date of Application", ""));

        type(keywords, data.getOrDefault("Keywords", ""));
        Thread.sleep(3000);
        type(notes, data.getOrDefault("Notes", ""));
        checkbox(data.getOrDefault("CheckBox Consent", ""));
    }

    private void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(text);
    }

    private void setDate(By locator, String dateText) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].value='';", element);
        js.executeScript("arguments[0].value=arguments[1];", element, dateText);
        js.executeScript("arguments[0].dispatchEvent(new Event('change'));", element);
        js.executeScript("arguments[0].dispatchEvent(new Event('input'));", element);
    }


    private void selectDropdown(By dropdownLocator, String optionValue) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));
        dropdown.click();

        By optionLocator = By.xpath("//div[@role='option' and normalize-space()='" + optionValue + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();
    }

    private void resumeUpload(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("Resume file not found at path: " + filePath);
        }

        WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(uploadInput));

        // Sometimes input is hidden → make it visible
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].style.display='block'; " +
                        "arguments[0].style.visibility='visible'; " +
                        "arguments[0].style.opacity=1;", fileInput
        );

        fileInput.sendKeys(file.getAbsolutePath());   // ✅ reliable way
    }


    private void checkbox(String text) {
        WebElement cb = driver.findElement(checkbox);

        if (text.equalsIgnoreCase("Yes") && !cb.isSelected()) {
            cb.click();
        } else if (text.equalsIgnoreCase("No") && cb.isSelected()) {
            cb.click();
        }
    }

    public void saveAction() {
        WebElement saveButton = driver.findElement(submitButton);
        saveButton.click();
    }

    public void cancelAction() { // made public
        WebElement cancelButtonElement = driver.findElement(cancelButton);
        cancelButtonElement.click();
    }
}
