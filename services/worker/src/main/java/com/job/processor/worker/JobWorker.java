package com.job.processor.worker;

import java.time.Duration;
import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import com.job.processor.common.Job;
import com.job.processor.common.JobRepository;

@Component
public class JobWorker implements CommandLineRunner {
    private RedisTemplate<String, String> redisTemplate;
    private final JobRepository jobRepository;
    private static final String QUEUE_KEY = "jobs";

    public JobWorker(RedisTemplate<String, String> redisTemplate, JobRepository jobRepository) {
        this.redisTemplate = redisTemplate;
        this.jobRepository = jobRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Worker started");

        while (true) {
            String jobId = redisTemplate.opsForList().leftPop(QUEUE_KEY, Duration.ofSeconds(30));

            if (jobId == null)
                continue;
            
            processJob(UUID.fromString(jobId));
        }
    }

    public void processJob(UUID jobId) {
        Job job = jobRepository.findById(jobId).orElse(null);
        
        if (job == null) {
            System.out.println("Job not found: " + jobId);
            return;
        }
            
        try {
            job.setStatus("PROCESSING");
            jobRepository.save(job);
            System.out.println("Processing job: " + jobId);

            Thread.sleep(5000); //fake work

            job.setStatus("DONE");
            job.setResult("Processed job: " + job.getPayload());
            jobRepository.save(job);
            System.out.println("Finished job: " + jobId);

        } catch (Exception e) {
            job.setStatus("FAILED");
            jobRepository.save(job);
            System.out.println("Failed job: " + jobId);
        }
    }
}
