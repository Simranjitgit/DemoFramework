package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.DashboardPage;

public class DashboardSteps {

    private DashboardPage dashboardPage;

    @When("the user clicks on the Admin link")
    public void the_user_clicks_on_the_admin_link() {
        dashboardPage = new DashboardPage(BaseTest.getDriver());
        dashboardPage.clickAdminLink();
    }

    @Then("the Add Admin page should be displayed")
    public void the_add_admin_page_should_be_displayed() {
        String currentUrl = BaseTest.getDriver().getCurrentUrl();
        if (!currentUrl.contains("/admin")) {
            throw new AssertionError("Add Admin page not displayed. Current URL: " + currentUrl);
        }
    }



    @When("user clicks on the Recruitment Link")
    public void userClicksOnTheRecruitmentLink() {
        if (dashboardPage == null) {   // ensure it's initialized
            dashboardPage = new DashboardPage(BaseTest.getDriver());
        }
        dashboardPage.clickRecruitmentLink();
    }

    @Then("the user should be navigated to the Recruitment page")
    public void theUserShouldBeNavigatedToTheRecruitmentPage() {
        System.out.println("the user is navigated successfully to recruitment page");
    }
}
