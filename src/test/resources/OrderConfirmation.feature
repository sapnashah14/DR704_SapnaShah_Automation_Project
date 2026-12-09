  Feature: Registration and Checkout Functionality

  Scenario: Register during checkout and place an order

    Given I am on Automation Exercise website home page
    When I add Blue Top to the cart
    And I navigate to the cart page
    And I click on the checkout button
    And I click on Register Login
    And I register a new account
    And I complete the checkout details
    And I place the order with dummy payment details
    Then the order confirmation message should be displayed