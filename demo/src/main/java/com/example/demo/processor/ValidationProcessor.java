package com.example.demo.processor;

import com.example.demo.model.Payment;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

/**
 * Validation Processor - Validates payment records
 */
@Component
public class ValidationProcessor implements ItemProcessor<Payment, Payment> {

    @Override
    public Payment process(Payment payment) {

        // Validate transaction ID
        if (payment.getTransactionId() == null || payment.getTransactionId().isEmpty()) {
            System.out.println("VALIDATION ERROR: Missing transaction ID for payment: " + payment.getId());
            return null;
        }

        // Validate account number
        if (payment.getAccountNumber() == null || payment.getAccountNumber().isEmpty()) {
            System.out.println("VALIDATION ERROR: Missing account number for payment: " + payment.getId());
            return null;
        }

        // Validate amount
        if (payment.getAmount() == null || payment.getAmount() <= 0) {
            System.out.println("VALIDATION ERROR: Invalid amount for payment: " + payment.getId());
            return null;
        }

        System.out.println("VALIDATION SUCCESS: Payment ID " + payment.getId() + " is valid");
        return payment;
    }
}

