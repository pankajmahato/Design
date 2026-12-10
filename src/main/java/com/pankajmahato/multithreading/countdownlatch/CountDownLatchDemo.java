package com.pankajmahato.multithreading.countdownlatch;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchDemo {

    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(4);

        Worker worker1 = new Worker(latch, 1000, "worker-1");
        Worker worker2 = new Worker(latch, 2000, "worker-2");
        Worker worker3 = new Worker(latch, 3000, "worker-3");
        Worker worker4 = new Worker(latch, 4000, "worker-4");

        worker1.start();
        worker2.start();
        worker3.start();
        worker4.start();
        latch.await();

        System.out.println(Thread.currentThread().getName() + " is completed.");
    }
}
