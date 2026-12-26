package com.broker;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class MessageQueue {

    private BlockingQueue<Message> queue;
    private MessageRepository repository;
    private Map<String, Integer> retryAttempts;

    private static final int MAX_RETRIES = 3;

    public MessageQueue(int capacity, MessageRepository repository) {
        queue = new ArrayBlockingQueue<>(capacity);
        this.repository = repository;
        this.retryAttempts = new ConcurrentHashMap<>();
    }

    public void publish(Message message) throws InterruptedException {

        if (!message.getContent().equals("STOP")) {
            repository.saveMessage(message);
        }

        queue.put(message);

        if (!message.getContent().equals("STOP")) {
            System.out.println("Published: " + message.getContent());
        }
    }

    public Message consume() throws InterruptedException {
        return queue.take();
    }

    public void acknowledge(Message message) {

        repository.markProcessed(message.getId());
        retryAttempts.remove(message.getId());

        System.out.println(
                "ACK received for message: " + message.getId()
        );
    }

    public void retryMessage(Message message) throws InterruptedException {

        int attempts = retryAttempts.merge(
                message.getId(), 1, Integer::sum
        );

        repository.incrementRetryCount(message.getId());

        if (attempts <= MAX_RETRIES) {

            queue.put(message);

            System.out.println(
                    "Retrying message: " + message.getContent() +
                    " | Attempt: " + attempts
            );

        } else {

            System.out.println(
                    "Maximum retries reached for: " + message.getContent()
            );
        }
    }

    public int size() {
        return queue.size();
    }
}