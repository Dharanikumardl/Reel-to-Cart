package com.reeltocart.infrastructure.queue;

import com.reeltocart.application.port.queue.JobQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class InMemoryJobQueue implements JobQueue {
    private static final Logger log = LoggerFactory.getLogger(InMemoryJobQueue.class);
    private final ExecutorService executor = Executors.newFixedThreadPool(2);

    @Override
    public void enqueue(String queueName, Runnable job) {
        executor.submit(() -> {
            log.info("Executing job in queue={}", queueName);
            job.run();
        });
    }
}
