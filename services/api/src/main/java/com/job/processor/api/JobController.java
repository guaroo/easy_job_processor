package com.job.processor.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

import com.job.processor.common.Job;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api")
public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/links")
    public ResponseEntity<Job> insertJob(@RequestParam("payload") String payload) {
        return new ResponseEntity<>(jobService.insertJob(payload), HttpStatus.OK);
    }
    
    @GetMapping("/links/{id}/stats")
    public ResponseEntity<Job> getMethodName(@PathVariable("id") UUID id) {
        return new ResponseEntity<Job>(jobService.findJob(id), HttpStatus.FOUND);
    }
    
}
