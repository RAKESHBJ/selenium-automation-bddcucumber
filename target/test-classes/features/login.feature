Feature: Login functionality

  Scenario: Successful Login

    Given User is on login page
    When User logs in with valid credentials
    Then User should land on Product page