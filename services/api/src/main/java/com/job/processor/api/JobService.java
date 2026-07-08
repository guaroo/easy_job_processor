package com.job.processor.api;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.job.processor.common.JobRepository;
import com.job.processor.common.Job;

@Service
public class JobService {
    private final JobRepository jobRepository;
    private final JobQueueService jobQueueService;

    public JobService(JobRepository jobRepository, JobQueueService jobQueueService) {
        this.jobRepository = jobRepository;
        this.jobQueueService = jobQueueService;
    }

    public Job insertJob(String payload) {
        Job job = new Job();

        job.setPayload(payload);
        job.setStatus("PENDING");
        job.setCreatedAt(Instant.now());
        job.setUpdatedAt(Instant.now());

        Job savedJob = jobRepository.save(job);

        jobQueueService.pushJob(savedJob.getId().toString());

        return savedJob;
    }

    public Job findJob(UUID id) {
        return jobRepository.findById(id).orElseThrow();
    }
}
