Feature: Payment API demo
  As a QA engineer
  I want to demonstrate REST-assured API testing with Cucumber and local AI-style payload generation

  Scenario: Create a payment request with generated payload
    Given a valid payment payload
    When I POST it to the payment endpoint
    Then the response status is 201
    And the response contains a non-empty payment id

  Scenario: Send a request to an invalid payment endpoint
    Given a valid payment payload
    When I POST it to the invalid payment endpoint
    Then the response status is 404

  Scenario: Test webhook reliability - simulate delayed webhook
    Given a valid payment payload
    When I POST it to the payment endpoint with a delay
    Then the response status is 201
    And the response contains a non-empty payment id

  Scenario: Test webhook reliability - drop webhook
    Given a valid payment payload
    When I POST it to a non-existent webhook endpoint
    Then the response status is 404

  Scenario: Test webhook reliability - retry validation
    Given a valid payment payload
    When I POST it to the payment endpoint and retry on failure
    Then the response status is 201
    And the response contains a non-empty payment id

  Scenario: Test refunds - full refund
    Given a valid refund payload for full amount
    When I POST it to the refund endpoint
    Then the response status is 201
    And the response contains a refund confirmation

  Scenario: Test refunds - partial refund
    Given a valid refund payload for partial amount
    When I POST it to the refund endpoint
    Then the response status is 201
    And the response contains a partial refund confirmation

  Scenario: Test refunds - failed refund
    Given an invalid refund payload
    When I POST it to the refund endpoint
    Then the response status is 400

  Scenario: Test refunds - timing validation
    Given a valid refund payload
    When I POST it to the refund endpoint
    Then the response time is less than 5000 milliseconds
