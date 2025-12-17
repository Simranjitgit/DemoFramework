Feature: User wants to recruit new employees


  Background:
    Given the browser is launched
    When the user opens the OrangeHRM login page
    And the user logs in using Excel data row 1
    Then the user should be redirected to the dashboard




  Scenario: user navigates to Recruitment Page

    Given user clicks on the Recruitment Link
    Then the user should be navigated to the Recruitment page


  Scenario: user recruits new employee
    Given the user is on the Add Recruitment Form
    When user fills the recruitment form from excel row 1
    And user clicks on submit button
    Then new employee gets recruited

