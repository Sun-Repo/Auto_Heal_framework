package com.demo.api;

public class RefundRequest {
    private Integer paymentId;
    private Double amount;
    private String reason;

    public Integer getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {
        this.paymentId = paymentId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getReason() {
        return reason;
    }

    public  void setReason(String reason) {
        this.reason = reason;
    }
}