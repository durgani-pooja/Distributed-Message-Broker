
package com.broker;

public class Consumer implements Runnable {

    private MessageQueue broker;
    private int consumerId;

    public Consumer(MessageQueue broker, int consumerId, MessageRepository repository) {
        this.broker = broker;
        this.consumerId = consumerId;
    }

    @Override
    public void run() {

        try {
            while (true) {

                Message message = broker.consume();

                if (message.getContent().equals("STOP")) {
                    System.out.println("Consumer " + consumerId + " stopped.");
                    break;
                }

                try {

                    System.out.println(
                            "Consumer " + consumerId +
                            " processing: " + message.getContent()
                    );

                    Thread.sleep(800);

                    // Simulate a processing failure for testing
                    if (message.getContent().equals("FAIL")) {
                        throw new RuntimeException("Simulated processing failure");
                    }

                    broker.acknowledge(message);

                    System.out.println(
                            "Consumer " + consumerId +
                            " completed: " + message.getContent()
                    );

                } catch (RuntimeException e) {

                    System.out.println(
                            "Consumer " + consumerId +
                            " failed: " + message.getContent()
                    );

                    broker.retryMessage(message);
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
