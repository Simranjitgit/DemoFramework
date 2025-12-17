Feature: Contact Sales functionality
  As an OrangeHRM user
  I want to submit a contact sales request
  So that the sales team can reach out to me with relevant information

  Background:
    Given the browser is launched
    When the user opens the OrangeHRM login page
    And the user logs in using Excel data row 1
    Then the user should be redirected to the dashboard

  @navigation
  Scenario: Navigate from Dashboard to Contact Sales Page
    Given the user is on the OrangeHRM Dashboard
    When the user clicks the OrangeHRM logo
    Then the user should be navigated to the OrangeHRM Home Page
    When the user clicks the Contact Sales button on the Homepage
    Then the user should be navigated to the Contact Sales Page
    When the user fills the contact information from Excel data row 1
    And the CAPTCHA verification is bypassed for testing
    And the user submits the Contact Sales form
    Then a confirmation message should be displayed
# @form_submission
# Scenario: Submit the Contact Sales form successfully
  # Given the user is on the Contact Sales Page