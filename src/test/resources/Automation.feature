Feature:
Cart Functionality

  @smoke
  Scenario:
Set Blue Top quantity to 2 and Verify in cart

    Given I am on Automation Exercise website home page
    When I open Blue Top product details page
    And I set the quantity to 2 and add it to cart
    And I navigate to the cart page
    Then I should see Blue Top with quantity 2 in the cart
