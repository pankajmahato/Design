package com.pankajmahato.multithreading.countdownlatch;

import java.util.concurrent.CountDownLatch;

public class Worker extends Thread {

    private int delay;
    private CountDownLatch latch;

    public Worker(CountDownLatch latch, int delay, String name) {
        super(name);
        this.latch = latch;
        this.delay = delay;
    }

    @Override
    public void run() {

        try {
            Thread.sleep(delay);
            latch.countDown();
            System.out.println(getName() + " is completed.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
