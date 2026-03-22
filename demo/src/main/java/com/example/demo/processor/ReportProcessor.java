package com.example.demo.processor;

import com.example.demo.model.Payment;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

/**
 * Report Processor - Prepares payment data for reporting
 */
@Component
public class ReportProcessor implements ItemProcessor<Payment, Payment> {

    @Override
    public Payment process(Payment payment) {
        System.out.println("Reporting Payment ID: " + payment.getId() +
                         ", Amount: " + payment.getAmount() +
                         ", Transaction: " + payment.getTransactionId());
        return payment;
    }
}

