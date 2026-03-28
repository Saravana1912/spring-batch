package com.example.demo.controller;

import com.example.demo.service.JobLauncherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Batch Job Controller - REST API to trigger batch jobs on demand
 */
@RestController
@RequestMapping("/api/jobs")
public class BatchJobController {

    @Autowired
    private JobLauncherService jobLauncherService;

    /**
     * GET /api/jobs/payment - Launch Payment Job
     */
    @GetMapping("/payment")
    public ResponseEntity<String> launchPaymentJob() {
        try {
            jobLauncherService.launchPaymentJob();
            return ResponseEntity.ok("Payment Job started successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error launching Payment Job: " + e.getMessage());
        }
    }

    /**
     * GET /api/jobs/report - Launch Report Job
     */
    @GetMapping("/report")
    public ResponseEntity<String> launchReportJob() {
        try {
            jobLauncherService.launchReportJob();
            return ResponseEntity.ok("Report Job started successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error launching Report Job: " + e.getMessage());
        }
    }

    /**
     * GET /api/jobs/validation - Launch Validation Job
     */
    @GetMapping("/validation")
    public ResponseEntity<String> launchValidationJob() {
        try {
            jobLauncherService.launchValidationJob();
            return ResponseEntity.ok("Validation Job started successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error launching Validation Job: " + e.getMessage());
        }
    }

    /**
     * GET /api/jobs/cleanup - Launch Cleanup Job
     */
    @GetMapping("/cleanup")
    public ResponseEntity<String> launchCleanupJob() {
        try {
            jobLauncherService.launchCleanupJob();
            return ResponseEntity.ok("Cleanup Job started successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error launching Cleanup Job: " + e.getMessage());
        }
    }

    /**
     * GET /api/jobs/all - Launch All Jobs in Sequence
     */
    @GetMapping("/all")
    public ResponseEntity<String> launchAllJobs() {
        try {
            jobLauncherService.launchAllJobs();
            return ResponseEntity.ok("All Jobs started successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error launching All Jobs: " + e.getMessage());
        }
    }

    /**
     * GET /api/jobs/run/{jobName} - Launch a specific job by name
     */
    @GetMapping("/run/{jobName}")
    public ResponseEntity<String> launchJobByName(@PathVariable String jobName) {
        try {
            switch (jobName.toLowerCase()) {
                case "payment":
                    jobLauncherService.launchPaymentJob();
                    return ResponseEntity.ok("Payment Job started successfully!");
                case "report":
                    jobLauncherService.launchReportJob();
                    return ResponseEntity.ok("Report Job started successfully!");
                case "validation":
                    jobLauncherService.launchValidationJob();
                    return ResponseEntity.ok("Validation Job started successfully!");
                case "cleanup":
                    jobLauncherService.launchCleanupJob();
                    return ResponseEntity.ok("Cleanup Job started successfully!");
                case "all":
                    jobLauncherService.launchAllJobs();
                    return ResponseEntity.ok("All Jobs started successfully!");
                default:
                    return ResponseEntity.badRequest().body("Unknown job: " + jobName);
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error launching job: " + e.getMessage());
        }
    }

    /**
     * GET /api/jobs/status - Get available jobs
     */
    @GetMapping("/status")
    public ResponseEntity<String> getJobsStatus() {
        System.out.println("hi sara");
        String status = "Available Batch Jobs:\n" +
                "1. Payment Job    - /api/jobs/payment\n" +
                "2. Report Job     - /api/jobs/report\n" +
                "3. Validation Job - /api/jobs/validation\n" +
                "4. Cleanup Job    - /api/jobs/cleanup\n" +
                "5. All Jobs       - /api/jobs/all\n" +
                "6. Run by name    - /api/jobs/run/{jobName}\n";
        return ResponseEntity.ok(status);

    }
}

