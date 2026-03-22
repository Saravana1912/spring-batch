package com.example.demo.writter;

import com.example.demo.model.Payment;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

/**
 * Report Writer - Writes payment reports to console/file
 */
@Component
public class ReportWriter implements ItemWriter<Payment> {

    @Override
    public void write(Chunk<? extends Payment> chunk) {
        System.out.println("=== REPORT WRITER ===");
        for (Payment payment : chunk) {
            System.out.println("Report: Payment " + payment.getId() +
                             " - TXN: " + payment.getTransactionId() +
                             " - Account: " + payment.getAccountNumber() +
                             " - Amount: $" + payment.getAmount());
        }
        System.out.println("=== END REPORT ===");
    }
}

