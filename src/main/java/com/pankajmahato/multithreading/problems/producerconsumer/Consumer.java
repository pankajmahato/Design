package com.pankajmahato.multithreading.problems.producerconsumer;

import java.util.Random;

public class Consumer implements Runnable {

    private final ProducerConsumer producerConsumer;

    public Consumer(ProducerConsumer producerConsumer) {
        this.producerConsumer = producerConsumer;
    }

    @Override
    public void run() {

        Random random = new Random();
        try {
            while (true) {
                producerConsumer.consume();
                Thread.sleep(1000 + random.nextInt(1000));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
