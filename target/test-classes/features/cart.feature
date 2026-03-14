Feature: Cart functionality

  Background:
    Given User is on login page
    When User logs in with valid credentials
    Then User should land on Product page

  Scenario: Add product to cart
    When User adds a product to the cart
    And User opens the cart
    Then Product should be displayed in the cart