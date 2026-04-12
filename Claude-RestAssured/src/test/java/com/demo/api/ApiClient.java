package com.demo.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ApiClient {
    private static final String BASE_URL = System.getenv().getOrDefault("PAYMENT_API_BASE_URL", "https://jsonplaceholder.typicode.com");

    public Response createPayment1(String string, PaymentRequest request) {
        return createPayment1("/posts", request);
    }

    public Response createRefund(RefundRequest request) {
        return RestAssured
                .given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/posts") // Using same endpoint for demo
                .then()
                .extract()
                .response();
    }

    public Response createPayment(String string, PaymentRequest paymentRequest) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createPayment'");
    }

    public Response createPayment(PaymentRequest paymentRequest) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createPayment'");
    }
}
