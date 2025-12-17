package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ExcelReader;

import java.util.List;
import java.util.Map;

public class LoginSteps extends BaseTest {

    public LoginPage loginPage;
    public DashboardPage dashboardPage;

    @Given("the browser is launched")
    public void browser_launched() {
        // Hooks should have launched browser. If not present, fallback to using system property.

            System.out.println("Browser already launched by Hooks");

    }

    @When("the user opens the OrangeHRM login page")
    public void openLoginPage() {
        System.out.println("✅ Navigated to base URL from config: " + getBaseUrl());
    }

    @And("the user logs in using Excel data row {int}")
    public void login_using_excel(int rowNumber) {

        String filePath = System.getProperty("user.dir") + "/src/test/resources/TestData1.xlsx";
        List<Map<String, String>> loginData = ExcelReader.getData(filePath, "Login");

        if (rowNumber < 1 || rowNumber > loginData.size()) {
            throw new RuntimeException("Invalid row number: " + rowNumber);
        }

        Map<String, String> row = loginData.get(rowNumber - 1); // Excel row (0-indexed)
        String username = row.get("Username");
        String password = row.get("Password");

        loginPage = new LoginPage(BaseTest.getDriver());
        loginPage.login(username, password);
    }

    @Then("the user should be redirected to the dashboard")
    public void verifyDashboard() {
        dashboardPage = new DashboardPage(BaseTest.getDriver());
        if (!dashboardPage.isDashboardVisible()) {
            throw new AssertionError("Dashboard is not visible");
        }
    }
}
