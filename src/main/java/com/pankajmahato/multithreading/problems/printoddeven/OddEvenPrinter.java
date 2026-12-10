package com.pankajmahato.multithreading.problems.printoddeven;

import java.util.concurrent.Semaphore;

public class OddEvenPrinter {

    private final int max;
    private final Semaphore oddSemaphore = new Semaphore(1);
    private final Semaphore evenSemaphore = new Semaphore(0);

    public OddEvenPrinter(int max) {
        this.max = max;
    }

    public void printOdd() {
        for (int i = 1; i <= max; i += 2) {
            try {
                oddSemaphore.acquire();
                System.out.println("Odd: " + i);
                evenSemaphore.release();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void printEven() {
        for (int i = 2; i <= max; i += 2) {
            try {
                evenSemaphore.acquire();
                System.out.println("Even: " + i);
                oddSemaphore.release();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
