Feature: Checkout Flow

  Background:
    Given User is on login page
    When User logs in with valid credentials
    Then User should land on Product page

  Scenario: Complete order
    When User adds a product to the cart
    And User opens the cart
    And User clicks checkout
    And User enters checkout information
    And User clicks continue
    And User finishes the order
    Then Order should be placed successfully