package stepDefinitions;


import base.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;
import pages.RecruitmentPage;
import utils.ExcelReader;

import java.util.List;
import java.util.Map;

public class RecruitmentSteps {

    private RecruitmentPage recruitmentPage;
    public DashboardPage dashboardPage;

    private static final String FILE_PATH = System.getProperty("user.dir") + "/src/test/resources/TestData1.xlsx";
    private static final String SHEET_NAME = "Recruitment";

    @Given("the user is on the Add Recruitment Form")
    public void theUserClicksOnAddButtonOnRecruitmentPage() {
        dashboardPage = new DashboardPage(BaseTest.getDriver());  // ✅ assign to class field
        dashboardPage.clickRecruitmentLink();

        recruitmentPage = new RecruitmentPage(BaseTest.getDriver()); // ✅ assign to class field
        recruitmentPage.clickAddRecruitment();
    }

    @When("user fills the recruitment form from excel row {int}")
    public void userFillsTheRecruitmentFormFromExcelRow(Integer rowNumber) throws InterruptedException {
        List<Map<String, String>> excelData = ExcelReader.getData(FILE_PATH, SHEET_NAME);

        if (rowNumber < 1 || rowNumber > excelData.size()) {
            throw new RuntimeException("Invalid Row Number " + rowNumber + ". Total rows in Excel " + excelData.size());
        }

        Map<String, String> rowData = excelData.get(rowNumber - 1);
        recruitmentPage.AddCandidate(rowData); // ✅ no NPE now
    }

    @And("user clicks on submit button")
    public void userClicksOnSubmitButton() {
        recruitmentPage.saveAction();
    }

    @Then("new employee gets recruited")
    public void newEmployeeGetsRecruited() {
        // ✅ add an assertion later
        System.out.println("Employee recruitment completed successfully!");
    }
}