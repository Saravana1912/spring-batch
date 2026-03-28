package com.example.demo.dto;

import com.example.demo.model.Payment;

/**
 * DTO for Payment Record Response
 */
public class PaymentResponse {
    private Long id;
    private String transactionId;
    private String accountNumber;
    private Double amount;
    private Boolean eligibleToLoan;
    private String message;
    private Long timestamp;

    // Constructors
    public PaymentResponse() {}

    public PaymentResponse(Payment payment, String message) {
        this.id = payment.getId();
        this.transactionId = payment.getTransactionId();
        this.accountNumber = payment.getAccountNumber();
        this.amount = payment.getAmount();
        this.eligibleToLoan = payment.getEligibleToLoan();
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public Boolean getEligibleToLoan() { return eligibleToLoan; }
    public void setEligibleToLoan(Boolean eligibleToLoan) { this.eligibleToLoan = eligibleToLoan; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getTimestamp() { return timestamp; }
    public void setTimestamp(Long timestamp) { this.timestamp = timestamp; }
}

