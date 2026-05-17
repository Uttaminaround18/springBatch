package com.example.springbatch.controller;

import com.example.springbatch.dto.BatchRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/batch")
@RequiredArgsConstructor
public class BatchController {

    private final JobLauncher jobLauncher;
    private final Job jsonToCsvJob;

    @PostMapping("/json-to-csv")
    public ResponseEntity<Map<String, Object>> convertJsonToCsv(@RequestBody BatchRequest request) throws Exception {

        JobParameters jobParameters = new JobParametersBuilder()
                .addString("inputFile", request.getInputFile())
                .addString("outputFile", request.getOutputFile())
                .addString("runTime", LocalDateTime.now().toString())
                .toJobParameters();

        JobExecution jobExecution = jobLauncher.run(jsonToCsvJob, jobParameters);

        Map<String, Object> response = new HashMap<>();
        response.put("jobId", jobExecution.getJobId());
        response.put("jobInstanceId", jobExecution.getJobInstance().getInstanceId());
        response.put("status", jobExecution.getStatus().toString());
        response.put("startTime", jobExecution.getStartTime());
        response.put("endTime", jobExecution.getEndTime());

        return ResponseEntity.ok(response);
    }
}