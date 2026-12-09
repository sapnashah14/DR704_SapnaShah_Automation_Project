Feature: Verify Register / Login prompt during guest checkout

  Scenario: Add product to cart as a guest and verify registration/login prompt
    Given I am on Automation Exercise website home page
    When I add Blue Top to the cart
    And I navigate to the cart page
    And I click on the checkout button
    Then the Register / Login prompt should be displayed
