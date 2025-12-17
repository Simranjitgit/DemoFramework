package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class DashboardPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    private final By adminLink = By.xpath("//a[normalize-space()='Admin' or contains(.,'Admin')]"); // generic locator
    private final By recruitmentLink1 = By. xpath("//span[normalize-space()='Recruitment']");




    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public boolean isDashboardVisible() {
        try {
            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
            return header.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAdminLink() {
        try {
            WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(adminLink));

            // Scroll into view (important in headless)
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);

            wait.until(ExpectedConditions.elementToBeClickable(link));
            link.click();
        } catch (Exception e) {
            // Fallback: force JS click and save a debug screenshot
            takeDebugScreenshot("admin_click_failed");
            try {
                WebElement link = driver.findElement(adminLink);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
            } catch (Exception ex) {
                throw new RuntimeException("❌ Failed to click Admin link even via JS: " + ex.getMessage());
            }
        }
    }

    public void clickRecruitmentLink() {
        try {
            // Expand sidebar if needed (headless mode often collapses it)
            try {
                WebElement sidebarToggle = driver.findElement(By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']"));
                if (sidebarToggle.isDisplayed()) {
                    sidebarToggle.click();
                    // small wait to allow animation
                    Thread.sleep(500);
                }
            } catch (Exception ignored) {}

            // Wait for presence first (not just clickable)
            WebElement recruitmentLink = wait.until(ExpectedConditions.presenceOfElementLocated(recruitmentLink1));

            // Scroll into view
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", recruitmentLink);

            // Use JS click as a fallback (works in headless)
            try {
                recruitmentLink.click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", recruitmentLink);
            }

        } catch (TimeoutException e) {
            System.out.println("❌ Recruitment link not clickable. Capturing debug screenshot...");
            takeDebugScreenshot("RecruitmentNotClickable");
            throw e;
        }
    }



    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }


    private void takeDebugScreenshot(String name) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("screenshots/" + name + ".png");
            dest.getParentFile().mkdirs();
            Files.copy(screenshot.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("📸 Saved debug screenshot: " + dest.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("Screenshot failed: " + e.getMessage());
        }
    }

}

