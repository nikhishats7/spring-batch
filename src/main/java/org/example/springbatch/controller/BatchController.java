package org.example.springbatch.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/batch")
@RequiredArgsConstructor
public class BatchController {

    private final JobLauncher jobLauncher;
    private final Job importCustomerJob;
    private final Job importCustomer2Job;

    // Start the job manually
    @GetMapping("/start")
    public String startJob() {
        try {
            JobParameters jobParameters = new JobParametersBuilder().addLong("startTime", System.currentTimeMillis()) // Prevent duplicate job error
                    .toJobParameters();
            try {
                JobExecution execution = jobLauncher.run(importCustomerJob, jobParameters);
                return "Job started. Status: " + execution.getStatus();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error starting job: " + e.getMessage();
        }
    }

    @PostMapping("/customer2")
    public String startJob2() {
        try {
            JobParameters jobParameters = new JobParametersBuilder().addLong("startTime", System.currentTimeMillis()) // Prevent duplicate job error
                    .toJobParameters();
            try {
                JobExecution execution = jobLauncher.run(importCustomer2Job, jobParameters);
                return "Job started. Status: " + execution.getStatus();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error starting job: " + e.getMessage();
        }
    }
}
