Feature: Login with Mobile and Place Order

  Scenario: Login with mobile and place an order with four items
    Given I am on the login page
    When I select mobile login
    And I enter mobile number
    And I enter OTP
    And I click the login button
    Then I should be logged in successfully
    When I add items to the cart
    Then I should see four items in the cart
    When I proceed to checkout
    And I confirm the order
    Then the order should be placed successfully