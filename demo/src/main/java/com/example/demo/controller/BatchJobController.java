package com.example.demo.controller;

import com.example.demo.dto.PaymentRequest;
import com.example.demo.service.JobLauncherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        String status = "Available Batch Jobs:\n" +
                "1. Payment Job    - /api/jobs/payment\n" +
                "2. Report Job     - /api/jobs/report\n" +
                "3. Validation Job - /api/jobs/validation\n" +
                "4. Cleanup Job    - /api/jobs/cleanup\n" +
                "5. All Jobs       - /api/jobs/all\n" +
                "6. Run by name    - /api/jobs/run/{jobName}\n";
        return ResponseEntity.ok(status);
    }

    @Autowired
    private com.example.demo.repository.PaymentRepository paymentRepository;

    /**
     * POST /api/jobs/payment/records - Insert Payment Record with Eligibility Check
     * Inserts payment record into database if amount > 60000.00
     */
    @PostMapping("/payment/records")
    public ResponseEntity<?> insertPaymentRecord(@RequestBody com.example.demo.dto.PaymentRequest paymentRequest) {
        try {
            // Validate input
            if (paymentRequest.getAmount() == null || paymentRequest.getAmount() <= 0) {
                Map<String, Object> error = new HashMap<>();
                error.put("status", "FAILED");
                error.put("message", "Amount must be greater than 0");
                error.put("timestamp", System.currentTimeMillis());
                return ResponseEntity.badRequest().body(error);
            }

            // Check eligibility criteria: amount > 60000.00
            boolean isEligible = paymentRequest.getAmount() > 60000.00;

            if (!isEligible) {
                Map<String, Object> response = new HashMap<>();
                response.put("status", "REJECTED");
                response.put("message", "Payment amount must be greater than 60000.00 to be eligible");
                response.put("receivedAmount", paymentRequest.getAmount());
                response.put("requiredMinimum", 60000.00);
                response.put("timestamp", System.currentTimeMillis());
                return ResponseEntity.status(400).body(response);
            }

            // Create Payment entity
            com.example.demo.model.Payment payment = new com.example.demo.model.Payment();
            payment.setTransactionId(paymentRequest.getTransactionId());
            payment.setAccountNumber(paymentRequest.getAccountNumber());
            payment.setAmount(paymentRequest.getAmount());
            payment.setEligibleToLoan(true); // Set to true since amount > 60000.00

            // Save to database
            com.example.demo.model.Payment savedPayment = paymentRepository.save(payment);

            // Return success response
            Map<String, Object> response = new HashMap<>();
            response.put("status", "SUCCESS");
            response.put("message", "Payment record inserted successfully with eligibility = true");
            response.put("id", savedPayment.getId());
            response.put("transactionId", savedPayment.getTransactionId());
            response.put("accountNumber", savedPayment.getAccountNumber());
            response.put("amount", savedPayment.getAmount());
            response.put("eligibleToLoan", savedPayment.getEligibleToLoan());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("status", "ERROR");
            error.put("message", "Error processing payment record: " + e.getMessage());
            error.put("timestamp", System.currentTimeMillis());
            return ResponseEntity.status(500).body(error);
        }
    }

    /**
     * POST /api/jobs/payment/batch - Insert Multiple Payment Records
     * Bulk insert payment records with eligibility check
     */
    @PostMapping("/payment/batch")
    public ResponseEntity<?> insertMultiplePayments(@RequestBody List<PaymentRequest> payments)   {
        try {
            java.util.List<com.example.demo.model.Payment> successfulPayments = new java.util.ArrayList<>();
            java.util.List<Map<String, Object>> failedPayments = new java.util.ArrayList<>();

            for (com.example.demo.dto.PaymentRequest paymentRequest : payments) {
                // Validate amount
                if (paymentRequest.getAmount() == null || paymentRequest.getAmount() <= 0) {
                    Map<String, Object> failed = new HashMap<>();
                    failed.put("transactionId", paymentRequest.getTransactionId());
                    failed.put("reason", "Invalid amount");
                    failedPayments.add(failed);
                    continue;
                }

                // Check eligibility
                if (paymentRequest.getAmount() > 60000.00) {
                    com.example.demo.model.Payment payment = new com.example.demo.model.Payment();
                    payment.setTransactionId(paymentRequest.getTransactionId());
                    payment.setAccountNumber(paymentRequest.getAccountNumber());
                    payment.setAmount(paymentRequest.getAmount());
                    payment.setEligibleToLoan(true);

                    com.example.demo.model.Payment saved = paymentRepository.save(payment);
                    successfulPayments.add(saved);
                } else {
                    Map<String, Object> failed = new HashMap<>();
                    failed.put("transactionId", paymentRequest.getTransactionId());
                    failed.put("amount", paymentRequest.getAmount());
                    failed.put("reason", "Amount must be greater than 60000.00");
                    failedPayments.add(failed);
                }
            }

            Map<String, Object> response = new HashMap<>();
            response.put("status", "COMPLETED");
            response.put("successfulInserts", successfulPayments.size());
            response.put("failedInserts", failedPayments.size());
            response.put("totalProcessed", payments.size());
            response.put("successfulPayments", successfulPayments);
            response.put("failedPayments", failedPayments);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("status", "ERROR");
            error.put("message", "Error processing batch payments: " + e.getMessage());
            error.put("timestamp", System.currentTimeMillis());
            return ResponseEntity.status(500).body(error);
        }
    }
}
