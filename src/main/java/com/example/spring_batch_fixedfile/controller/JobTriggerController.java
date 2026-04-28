package com.example.spring_batch_fixedfile.controller;

import java.util.Map;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/trigger-job")
public class JobTriggerController {

    private final JobLauncher jobLauncher;
    private final Job settlementJob;

    public JobTriggerController(JobLauncher jobLauncher, Job settlementJob) {
        this.jobLauncher = jobLauncher;
        this.settlementJob = settlementJob;
    }

    @PostMapping
    public ResponseEntity<String> triggerJob(@RequestBody Map<String, String> payload) throws Exception {
        JobParametersBuilder builder = new JobParametersBuilder()
                .addString("settlementDate", payload.get("settlementDate"))
                .addString("outputFileName", payload.get("outputFileName"))
                .addString("recordType", payload.get("recordType"))
                .addLong("timestamp", System.currentTimeMillis()); // uniqueness

        JobExecution execution = jobLauncher.run(settlementJob, builder.toJobParameters());
        return ResponseEntity.ok("Job started with ID: " + execution.getId());
    }
}

