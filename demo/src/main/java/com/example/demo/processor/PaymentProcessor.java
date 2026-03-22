package com.example.demo.processor;

import com.example.demo.model.Payment;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class PaymentProcessor implements ItemProcessor<Payment, Payment> {

    @Override
    public Payment process(Payment payment) {

        // Business validation
        if (payment.getAmount() == null || payment.getAmount() <= 0) {
            return null; // skip invalid record
        }

        // Only process payments with amount > 50000.00
        if (payment.getAmount() <= 50000.00) {
            return null; // skip payments not eligible for loan
        }

        // Set eligible to loan flag based on amount > 50000.00
        payment.setEligibleToLoan(payment.getAmount() > 50000.00);

        return payment;
    }
}
