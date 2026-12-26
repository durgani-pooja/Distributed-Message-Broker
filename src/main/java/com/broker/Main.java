package com.broker;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        MessageRepository repository = new MessageRepository();

        MessageQueue broker = new MessageQueue(10, repository);

        Thread consumer1 =
                new Thread(new Consumer(broker, 1, repository));

        System.out.println("Starting Distributed Message Broker...\n");

        consumer1.start();

        // Test a message that fails processing
        broker.publish(new Message("FAIL"));

        // Allow the consumer to complete its retry attempts
        Thread.sleep(6000);

        // Stop the consumer
        broker.publish(new Message("STOP"));

        consumer1.join();

        System.out.println("\nDistributed Message Broker stopped.");
        System.out.println("Remaining messages: " + broker.size());
    }
}