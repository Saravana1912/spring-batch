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
 * Validation Job - Validates payment data before processing
 */
@Configuration
public class ValidationJobConfig {

    @Bean
    public Job validationJob(JobRepository jobRepository, Step validationStep) {
        return new JobBuilder("validationJob", jobRepository)
                .start(validationStep)
                .build();
    }

    @Bean
    public Step validationStep(JobRepository jobRepository,
                              PlatformTransactionManager transactionManager,
                              ItemReader<Payment> reader,
                              ItemProcessor<Payment, Payment> validationProcessor,
                              ItemWriter<Payment> validationWriter) {

        return new StepBuilder("validationStep", jobRepository)
                .<Payment, Payment>chunk(5, transactionManager)
                .reader(reader)
                .processor(validationProcessor)
                .writer(validationWriter)
                .build();
    }
}

