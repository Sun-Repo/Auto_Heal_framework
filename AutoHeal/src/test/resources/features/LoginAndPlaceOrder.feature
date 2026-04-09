Feature: Login and Place Order in Grocery App

  Scenario: Login and place an order with four items
    Given I am on the login page
    When I enter username "testuser" and password "password"
    And I click the login button
    Then I should be logged in successfully
    When I add items to the cart
    Then I should see four items in the cart
    When I proceed to checkout
    And I confirm the order
    Then the order should be placed successfully