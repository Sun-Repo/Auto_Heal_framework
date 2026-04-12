package com.demo.ai;

import com.demo.api.PaymentRequest;
import com.github.javafaker.Faker;

public class LocalAIDemo {
    private final Faker faker = new Faker();

    /**
     * Generates a realistic payment-style payload based on a natural language prompt.
     * This is a free local demo and does not call any paid AI service.
     */
    public PaymentRequest generatePaymentPayload(String prompt) {
        PaymentRequest request = new PaymentRequest();
        request.setUserId(faker.number().numberBetween(1, 1000));
        request.setTitle("Payment for order " + faker.number().digits(6));
        request.setBody("Amount: " + faker.commerce().price() + " USD. " + prompt + " - " + faker.lorem().sentence());
        return request;
    }
}
