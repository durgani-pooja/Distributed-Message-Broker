package com.broker;

public class Producer implements Runnable {

    private MessageQueue broker;
    private int producerId;
    private int numberOfMessages;

    public Producer(MessageQueue broker, int producerId,
                    int numberOfMessages) {
        this.broker = broker;
        this.producerId = producerId;
        this.numberOfMessages = numberOfMessages;
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= numberOfMessages; i++) {

                String content =
                        "Message " + i + " from Producer " + producerId;

                Message message = new Message(content);

                broker.publish(message);

                Thread.sleep(300);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}