package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.HomePage;

public class HomePageSteps {

    private HomePage homePage;

    @When("the user clicks the OrangeHRM logo")
    public void clickLogo() {
        homePage = new HomePage(BaseTest.getDriver());
        homePage.clickLogo();
    }


    @Then("the user should be navigated to the OrangeHRM Home Page")
    public void the_user_should_be_navigated_to_the_OrangeHRM_Home_Page(){
        System.out.println("the user should be navigated to the OrangeHRM Home Page");

    }

    @Given("the user is on the OrangeHRM Dashboard")
    public void the_user_is_on_the_OrangeHRM_Dashboard(){
        System.out.println("the user is on the OrangeHRM Dashboard");

    }





@And("the user clicks the Contact Sales button on the Homepage")
    public void the_user_clicks_on_the_Contact_Sales_button() {

        homePage.clickContactSalesMainButton();
    }


    @Then("the user should be navigated to the Contact Sales Page")
    public void the_user_should_be_navigated_to_the_Contacts_Page(){
        System.out.println("the user should be navigated to the Contacts Page");

    }

}
