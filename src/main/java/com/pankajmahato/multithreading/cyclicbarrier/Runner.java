package com.pankajmahato.multithreading.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class Runner implements Runnable {

    public static CyclicBarrier cyclicBarrier = new CyclicBarrier(3);

    public static void main(String[] args) {
        System.out.println("Number of parties required to trip the barrier: " + cyclicBarrier.getParties());
        System.out.println("Sum of product and sum = " + (Computation1.product + Computation2.sum));

        Computation1 computation1 = new Computation1();
        Computation2 computation2 = new Computation2();

        Thread thread1 = new Thread(computation1);
        Thread thread2 = new Thread(computation2);

        thread1.start();
        thread2.start();

        try {
            cyclicBarrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            e.printStackTrace();
        }

        System.out.println("Sum of product and sum = " + (Computation1.product + Computation2.sum));

        cyclicBarrier.reset();

        System.out.println("Barrier reset");
    }

    @Override
    public void run() {
        Runner runner = new Runner();
        Thread thread = new Thread(runner);
        thread.start();
    }
}
