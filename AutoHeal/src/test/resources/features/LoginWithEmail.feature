Feature: Login with Email and Place Order

  Scenario: Login with email and place an order with four items
    Given I am on the login page
    When I select email login
    And I enter email and password
    And I click the login button
    Then I should be logged in successfully
    When I add items to the cart
    Then I should see four items in the cart
    When I proceed to checkout
    And I confirm the order
    Then the order should be placed successfully