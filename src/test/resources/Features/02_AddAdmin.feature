Feature: Add new admin user

  Background:
    Given the browser is launched
    When the user opens the OrangeHRM login page
    And the user logs in using Excel data row 1
    Then the user should be redirected to the dashboard

  Scenario: Navigate to Add Admin page
    When the user clicks on the Admin link
    Then the Add Admin page should be displayed

  Scenario: Add a new admin user successfully
    Given the user is on the Add User form
    When the user provides admin details from Excel row 2
    And the user submits the form

