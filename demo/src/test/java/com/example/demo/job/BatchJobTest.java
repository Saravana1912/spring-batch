package com.example.demo.job;

import com.example.demo.service.JobLauncherService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Batch Job Test Cases - Test individual jobs
 */
@SpringBootTest
@ActiveProfiles("test")
class BatchJobTest {

    @Autowired
    private JobLauncherService jobLauncherService;

    /**
     * Test Payment Job
     */
    @Test
    void testPaymentJob() throws Exception {
        System.out.println("\n\n====== TEST: Payment Job ======");
        jobLauncherService.launchPaymentJob();
        System.out.println("====== PAYMENT JOB TEST PASSED ======\n");
    }

    /**
     * Test Report Job
     */
    @Test
    void testReportJob() throws Exception {
        System.out.println("\n\n====== TEST: Report Job ======");
        jobLauncherService.launchReportJob();
        System.out.println("====== REPORT JOB TEST PASSED ======\n");
    }

    /**
     * Test Validation Job
     */
    @Test
    void testValidationJob() throws Exception {
        System.out.println("\n\n====== TEST: Validation Job ======");
        jobLauncherService.launchValidationJob();
        System.out.println("====== VALIDATION JOB TEST PASSED ======\n");
    }

    /**
     * Test Cleanup Job
     */
    @Test
    void testCleanupJob() throws Exception {
        System.out.println("\n\n====== TEST: Cleanup Job ======");
        jobLauncherService.launchCleanupJob();
        System.out.println("====== CLEANUP JOB TEST PASSED ======\n");
    }

    /**
     * Test All Jobs in Sequence
     */
    @Test
    void testAllJobsInSequence() throws Exception {
        System.out.println("\n\n====== TEST: All Jobs in Sequence ======");
        jobLauncherService.launchAllJobs();
        System.out.println("====== ALL JOBS TEST PASSED ======\n");
    }
}

