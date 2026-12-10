package com.pankajmahato.multithreading.problems.producerconsumer;

import java.util.Random;

public class Producer implements Runnable {

    private final ProducerConsumer producerConsumer;
    private int item = 0;

    public Producer(ProducerConsumer producerConsumer) {
        this.producerConsumer = producerConsumer;
    }

    @Override
    public void run() {

        Random random = new Random();
        try {
            while (true) {
                producerConsumer.produce(++item);
                Thread.sleep(1000 + random.nextInt(1000));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
