Feature: Place Order in Grocery App

  Scenario: Place an order with four items
    Given I am logged in as a privileged user
    When I add items to the cart
    Then I should see four items in the cart
    When I apply coupons for items
    When I proceed to checkout
    And I confirm the order
    Then the order should be placed successfully
    Then I validate coupons via API before placing order
    Then I validate order with coupons via API after placing order