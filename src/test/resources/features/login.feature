Feature: Login functionality

  Scenario: User logs into ParaBank successfully
    Given user is on the login page
    When user enters username "john"
    And user enters password "demo"
    And user clicks login button
    Then user should be logged in successfully