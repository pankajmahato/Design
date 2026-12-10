package com.pankajmahato.multithreading.problems.print123;

public class SharedPrinter {

    private volatile int turn = 0;

    public synchronized void printNumber(int number, int turn, int maxNumber) {
        try {
            while (this.turn != turn && this.turn <= maxNumber) {
                wait();
            }

            if (number <= maxNumber && this.turn == turn) {
                System.out.println(number + " " + Thread.currentThread().getName());

                this.turn = (this.turn + 1) % 3;
            }
            
            notifyAll();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
