Feature: Logout functionality

  Background:
    Given User is logged in

  Scenario: Logout from application
    When User logs out from the application
    Then User should be redirected to login page