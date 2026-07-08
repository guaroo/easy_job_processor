package com.job.processor.api;

import java.time.Duration;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class JobQueueService {

    private final RedisTemplate<String, String> redisTemplate;
    private static final String QUEUE_KEY = "jobs";

    public JobQueueService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void pushJob(String jobId) {
        redisTemplate.opsForList().rightPush(QUEUE_KEY, jobId);
    }

    public String popJob() {
        // blocking pop, waits until something's available - this is what your worker will use
        return redisTemplate.opsForList().leftPop(QUEUE_KEY, Duration.ofSeconds(30));
    }
}