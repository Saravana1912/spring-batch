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
 * Report Job - Generates a report of all processed payments
 */
@Configuration
public class ReportJobConfig {

    @Bean
    public Job reportJob(JobRepository jobRepository, Step reportStep) {
        return new JobBuilder("reportJob", jobRepository)
                .start(reportStep)
                .build();
    }

    @Bean
    public Step reportStep(JobRepository jobRepository,
                          PlatformTransactionManager transactionManager,
                          ItemReader<Payment> reader,
                          ItemProcessor<Payment, Payment> reportProcessor,
                          ItemWriter<Payment> reportWriter) {

        return new StepBuilder("reportStep", jobRepository)
                .<Payment, Payment>chunk(5, transactionManager)
                .reader(reader)
                .processor(reportProcessor)
                .writer(reportWriter)
                .build();
    }
}

