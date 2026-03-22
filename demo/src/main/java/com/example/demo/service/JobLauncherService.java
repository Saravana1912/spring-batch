package com.example.demo.service;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;

/**
 * Job Launcher Service - Launch specific batch jobs on demand
 */
@Service
public class JobLauncherService {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Map<String, Job> jobs;

    /**
     * Launch a job by name
     */
    public void launchJobByName(String jobName) throws Exception {
        Job job = jobs.get(jobName);
        if (job == null) {
            throw new IllegalArgumentException("Job not found: " + jobName);
        }

        JobParameters jobParameters = new JobParametersBuilder()
                .addLong("time", System.currentTimeMillis())
                .toJobParameters();

        jobLauncher.run(job, jobParameters);
    }

    /**
     * Launch Payment Job
     */
    public void launchPaymentJob() throws Exception {
        System.out.println("\n========================================");
        System.out.println("LAUNCHING PAYMENT JOB");
        System.out.println("========================================\n");

        launchJobByName("paymentJob");

        System.out.println("\n========================================");
        System.out.println("PAYMENT JOB COMPLETED");
        System.out.println("========================================\n");
    }

    /**
     * Launch Report Job
     */
    public void launchReportJob() throws Exception {
        System.out.println("\n========================================");
        System.out.println("LAUNCHING REPORT JOB");
        System.out.println("========================================\n");

        launchJobByName("reportJob");

        System.out.println("\n========================================");
        System.out.println("REPORT JOB COMPLETED");
        System.out.println("========================================\n");
    }

    /**
     * Launch Validation Job
     */
    public void launchValidationJob() throws Exception {
        System.out.println("\n========================================");
        System.out.println("LAUNCHING VALIDATION JOB");
        System.out.println("========================================\n");

        launchJobByName("validationJob");

        System.out.println("\n========================================");
        System.out.println("VALIDATION JOB COMPLETED");
        System.out.println("========================================\n");
    }

    /**
     * Launch Cleanup Job
     */
    public void launchCleanupJob() throws Exception {
        System.out.println("\n========================================");
        System.out.println("LAUNCHING CLEANUP JOB");
        System.out.println("========================================\n");

        launchJobByName("cleanupJob");

        System.out.println("\n========================================");
        System.out.println("CLEANUP JOB COMPLETED");
        System.out.println("========================================\n");
    }

    /**
     * Launch All Jobs in Sequence
     */
    public void launchAllJobs() throws Exception {
        System.out.println("\n\n");
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      LAUNCHING ALL BATCH JOBS          ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        launchValidationJob();
        launchPaymentJob();
        launchReportJob();
        launchCleanupJob();

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      ALL BATCH JOBS COMPLETED          ║");
        System.out.println("╚════════════════════════════════════════╝\n\n");
    }
}

