package com.example.demo.writter;

import com.example.demo.model.Payment;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

/**
 * Validation Writer - Writes validation results
 */
@Component
public class ValidationWriter implements ItemWriter<Payment> {

    @Override
    public void write(Chunk<? extends Payment> chunk) {
        System.out.println("=== VALIDATION WRITER ===");
        System.out.println("Total valid records processed: " + chunk.size());
        for (Payment payment : chunk) {
            System.out.println("Validated Payment ID: " + payment.getId());
        }
        System.out.println("=== VALIDATION COMPLETE ===");
    }
}

