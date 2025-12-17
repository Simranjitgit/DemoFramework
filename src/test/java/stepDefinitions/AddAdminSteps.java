package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.AddAdminPage;
import pages.DashboardPage;
import utils.ExcelReader;

import java.util.List;
import java.util.Map;

public class AddAdminSteps {

    private AddAdminPage addAdminPage;
    public DashboardPage dashboardPage;

    // Excel configuration
    private static final String FILE_PATH = System.getProperty("user.dir") + "/src/test/resources/TestData1.xlsx";
    private static final String SHEET_NAME = "AddAdmin";

    @Given("the user is on the Add User form")
    public void the_user_is_on_the_add_user_form() {
        dashboardPage = new DashboardPage(BaseTest.getDriver());

        // Navigate to Admin page
        dashboardPage.clickAdminLink();

        // Create AddAdminPage instance
        addAdminPage = new AddAdminPage(BaseTest.getDriver());

        // Click on Add button
        addAdminPage.clickAddButton();
    }

    @When("the user provides admin details from Excel row {int}")
    public void the_user_provides_admin_details_from_excel_row(Integer rowNumber) {
        // Read all data from Excel
        List<Map<String, String>> excelData = ExcelReader.getData(FILE_PATH, SHEET_NAME);

        // Validate row number (1-based index for feature file)
        if (rowNumber < 1 || rowNumber > excelData.size()) {
            throw new RuntimeException(
                    "Invalid row number: " + rowNumber + ". Total rows in Excel: " + excelData.size()
            );
        }

        // Fetch row data (convert to 0-based index for List)
        Map<String, String> rowData = excelData.get(rowNumber - 1);

        // Fill the form using data
        addAdminPage.fillAddAdminForm(rowData);
    }

    @And("the user submits the form")
    public void the_user_submits_the_form() {
        addAdminPage.submitForm();
    }

    /*
    @Then("a success message should be displayed")
    public void a_success_message_should_be_displayed() {
        if (!addAdminPage.isSuccessMessageDisplayed()) {
            throw new AssertionError("Success message was not displayed!");
        }
    }*/
}
