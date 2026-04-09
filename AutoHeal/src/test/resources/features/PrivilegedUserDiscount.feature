Feature: Privileged User Discount

  Scenario: Privileged user gets discounts and validates rates with API
    Given I am on the login page
    When I select email login
    And I enter privileged user email and password
    And I click the login button
    Then I should be logged in as privileged user
    When I add items to the cart
    Then I should see discounted prices for items
    When I apply coupons for items
    Then I validate coupons via API before placing order
    When I proceed to checkout
    And I confirm the order
    Then the order should be placed successfully
    And I validate order with coupons via API after placing order
    And I validate order with coupons via API after placing order