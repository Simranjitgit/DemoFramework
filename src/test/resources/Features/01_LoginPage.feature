Feature: Login functionality

  Scenario: User logs in successfully
    Given the browser is launched
    When the user opens the OrangeHRM login page
    And the user logs in using Excel data row 1
    Then the user should be redirected to the dashboard
