package com.reeltocart.application.port.queue;

public interface JobQueue {
    void enqueue(String queueName, Runnable job);
}
