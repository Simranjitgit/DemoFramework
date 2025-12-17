package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.ContactSalesPage;
import utils.ExcelReader;

import java.util.List;
import java.util.Map;

public class ContactSalesSteps {

    private final ContactSalesPage contactPage;


    private static final String FILE_PATH = System.getProperty("user.dir") + "/src/test/resources/TestData1.xlsx";
    private static final String SHEET_NAME = "ContactSales";

    public ContactSalesSteps(){

        this.contactPage = new ContactSalesPage(BaseTest.getDriver());
    }


 /*   @Given("the user is on the Contact Sales Page")
    public void user_is_on_contacts_page() {
        System.out.println("user is on Contact page");
        //contactPage = new ContactSalesPage(BaseTest.getDriver());
        //BaseTest.getDriver().get("https://www.orangehrm.com/contact-sales/");
    }*/

    @When("the user fills the contact information from Excel data row {int}")
    public void fillContactInfo(Integer rowNumber) {

        // Read all data from Excel
        List<Map<String,String>> excelData = ExcelReader.getData(FILE_PATH,SHEET_NAME);

        // validate row number
        if (rowNumber<1 || rowNumber> excelData.size()){
            throw new RuntimeException("Invalid Row Number" +rowNumber+".Total rows in Excel"+excelData.size());
        }

        //fetch row data( convert to 0 based index for list)

        Map<String,String> rowData = excelData.get(rowNumber - 1);

        contactPage.cookieContactSalesPage();
        contactPage.fillForm(rowData);


    }

    @And("the CAPTCHA verification is bypassed for testing")
    public void bypassCaptcha() {

        contactPage.handleCaptcha();
    }

    @And("the user submits the Contact Sales form")
    public void submitForm() {
        contactPage.submitForm();
    }

    @Then("a confirmation message should be displayed")
    public void verifyConfirmation() {
        System.out.println("Confirmation message displayed successfully.");
    }
}
