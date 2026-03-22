package com.example.demo.job;

import org.springframework.batch.core.*;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * Cleanup Job - Performs cleanup tasks (e.g., delete old records)
 */
@Configuration
public class CleanupJobConfig {

    @Bean
    public Job cleanupJob(JobRepository jobRepository, Step cleanupStep) {
        return new JobBuilder("cleanupJob", jobRepository)
                .start(cleanupStep)
                .build();
    }

    @Bean
    public Step cleanupStep(JobRepository jobRepository,
                           PlatformTransactionManager transactionManager) {

        return new StepBuilder("cleanupStep", jobRepository)
                .tasklet(cleanupTasklet(), transactionManager)
                .build();
    }

    @Bean
    public Tasklet cleanupTasklet() {
        return (contribution, chunkContext) -> {
            System.out.println("Starting cleanup task...");
            System.out.println("Cleanup: Deleting old records from payments table");
            System.out.println("Cleanup: Archiving processed records");
            System.out.println("Cleanup completed successfully!");
            return RepeatStatus.FINISHED;
        };
    }
}

