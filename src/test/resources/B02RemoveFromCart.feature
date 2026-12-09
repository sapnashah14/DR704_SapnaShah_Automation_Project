Feature: Remove From Cart functionality

  Scenario: Remove Blue Top from cart and verify cart is empty
    Given I am on Automation Exercise website home page
    When I add Blue Top to the cart
    And I navigate to the cart page
    And I remove Blue Top from the cart
    Then the cart should be empty
