package com.pankajmahato.multithreading.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Computation2 implements Runnable {

    public static int sum = 0;

    @Override
    public void run() {
        System.out.println("Is barrier broken? " + Runner.cyclicBarrier.isBroken());
        sum = 10 + 20;

        try {
            Runner.cyclicBarrier.await(3000, TimeUnit.MILLISECONDS);
            System.out.println("Number of parties waiting at barrier: " + Runner.cyclicBarrier.getNumberWaiting());
        } catch (BrokenBarrierException | InterruptedException | TimeoutException e) {
            e.printStackTrace();
        }
    }
}
