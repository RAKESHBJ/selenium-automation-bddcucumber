Feature: Product Page

  Background:
    Given User is on login page
    When User logs in with valid credentials
    Then User should land on Product page

  Scenario: Print all products
    When User prints all product names and prices

  Scenario Outline: Sort products
    When User sorts products by "<sortType>"

    Examples:
      | sortType |
      | Price (low to high) |
      | Price (high to low) |
      | Name (A to Z) |
      | Name (Z to A) |