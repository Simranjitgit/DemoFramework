Feature: Homepage functionalities

  Background:
    Given the browser is launched
    When the user opens the OrangeHRM login page
    And the user logs in using Excel data row 1
    Then the user should be redirected to the dashboard

  Scenario: Navigate to the OrangeHRM Home Page
    Given the user is on the OrangeHRM Dashboard
    When the user clicks the OrangeHRM logo
    Then the user should be navigated to the OrangeHRM Home Page

