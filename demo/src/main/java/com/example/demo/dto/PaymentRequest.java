package com.example.demo.dto;

/**
 * DTO for Payment Record Request
 */
public class PaymentRequest {
    private String transactionId;
    private String accountNumber;
    private Double amount;

    // Constructors
    public PaymentRequest() {}

    public PaymentRequest(String transactionId, String accountNumber, Double amount) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    // Getters and Setters
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}

