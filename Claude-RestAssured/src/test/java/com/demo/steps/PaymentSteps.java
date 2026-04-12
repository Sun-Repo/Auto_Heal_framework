package com.demo.steps;

import com.demo.ai.LocalAIDemo;
import com.demo.api.ApiClient;
import com.demo.api.PaymentRequest;
import com.demo.api.RefundRequest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

public class PaymentSteps {
    private final ApiClient apiClient = new ApiClient();
    private final LocalAIDemo ai = new LocalAIDemo();
    private PaymentRequest paymentRequest;
    private RefundRequest refundRequest;
    private Response response;

    @Given("a valid payment payload")
    public void a_valid_payment_payload() {
        paymentRequest = ai.generatePaymentPayload("create a valid payment payload");
    }

    @When("I POST it to the payment endpoint")
    public void i_post_it_to_the_payment_endpoint() {
        response = apiClient.createPayment(paymentRequest);
    }

    @When("I POST it to the payment endpoint with a delay")
    public void i_post_it_to_the_payment_endpoint_with_a_delay() throws InterruptedException {
        Thread.sleep(2000); // Simulate delay
        response = apiClient.createPayment(paymentRequest);
    }

    @When("I POST it to a non-existent webhook endpoint")
    public void i_post_it_to_a_non_existent_webhook_endpoint() {
        response = apiClient.createPayment("/webhook/nonexistent", paymentRequest);
    }

    @When("I POST it to the payment endpoint and retry on failure")
    public void i_post_it_to_the_payment_endpoint_and_retry_on_failure() {
        int maxRetries = 3;
        for (int i = 0; i < maxRetries; i++) {
            response = apiClient.createPayment(paymentRequest);
            if (response.statusCode() == 201) {
                break;
            }
            try {
                Thread.sleep(1000); // Wait before retry
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Given("a valid refund payload for full amount")
    public void a_valid_refund_payload_for_full_amount() {
        refundRequest = new RefundRequest();
        refundRequest.setPaymentId(1);
        refundRequest.setAmount(100.0);
        refundRequest.setReason("Full refund requested");
    }

    @Given("a valid refund payload for partial amount")
    public void a_valid_refund_payload_for_partial_amount() {
        refundRequest = new RefundRequest();
        refundRequest.setPaymentId(1);
        refundRequest.setAmount(50.0);
        refundRequest.setReason("Partial refund requested");
    }

    @Given("an invalid refund payload")
    public void an_invalid_refund_payload() {
        refundRequest = new RefundRequest();
        refundRequest.setPaymentId(null); // Invalid
        refundRequest.setAmount(-100.0); // Invalid
        refundRequest.setReason("");
    }

    @Given("a valid refund payload")
    public void a_valid_refund_payload() {
        refundRequest = new RefundRequest();
        refundRequest.setPaymentId(1);
        refundRequest.setAmount(25.0);
        refundRequest.setReason("Test refund");
    }

    @When("I POST it to the refund endpoint")
    public void i_post_it_to_the_refund_endpoint() {
        response = apiClient.createRefund(refundRequest);
    }

    @Then("the response contains a refund confirmation")
    public void the_response_contains_a_refund_confirmation() {
        String refundId = response.jsonPath().getString("id");
        Assertions.assertThat(refundId).isNotBlank();
    }

    @Then("the response contains a partial refund confirmation")
    public void the_response_contains_a_partial_refund_confirmation() {
        String refundId = response.jsonPath().getString("id");
        Assertions.assertThat(refundId).isNotBlank();
    }

    @Then("the response time is less than {int} milliseconds")
    public void the_response_time_is_less_than_milliseconds(Integer maxTime) {
        long responseTime = response.getTime();
        Assertions.assertThat(responseTime).isLessThan(maxTime.longValue());
    }
}
