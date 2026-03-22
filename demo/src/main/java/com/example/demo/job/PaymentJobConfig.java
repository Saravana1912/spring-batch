package com.example.demo.job;

import com.example.demo.model.Payment;
import org.springframework.batch.core.*;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * Payment Job - Processes payment records and stores them to the database
 */
@Configuration
public class PaymentJobConfig {

    @Bean
    public Job paymentJob(JobRepository jobRepository, Step paymentStep) {
        return new JobBuilder("paymentJob", jobRepository)
                .start(paymentStep)
                .build();
    }

    @Bean
    public Step paymentStep(JobRepository jobRepository,
                           PlatformTransactionManager transactionManager,
                           ItemReader<Payment> reader,
                           ItemProcessor<Payment, Payment> paymentProcessor,
                           ItemWriter<Payment> writer) {

        return new StepBuilder("paymentStep", jobRepository)
                .<Payment, Payment>chunk(5, transactionManager)
                .reader(reader)
                .processor(paymentProcessor)
                .writer(writer)
                .build();
    }
}

