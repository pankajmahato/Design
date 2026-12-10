package com.pankajmahato.multithreading.problems.fizzbuzz;

public class FizzBuzz {

    private final int n;
    private int current = 1;
    private volatile int turn = 4;

    public FizzBuzz(int n) {
        this.n = n;
    }

    public synchronized void fizz() throws InterruptedException {
        while (current <= n) {
            while (current <= n && turn != 1) {
                wait();
            }

            if (current > n) {
                break;
            }

            System.out.println("Fizz");
            current++;
            turn = getNextTurn(current);
            notifyAll();
        }
    }

    public synchronized void buzz() throws InterruptedException {
        while (current <= n) {
            while (current <= n && turn != 2) {
                wait();
            }

            if (current > n) {
                break;
            }

            System.out.println("Buzz");
            current++;
            turn = getNextTurn(current);
            notifyAll();
        }
    }

    public synchronized void fizzbuzz() throws InterruptedException {
        while (current <= n) {
            while (current <= n && turn != 3) {
                wait();
            }

            if (current > n) {
                break;
            }

            System.out.println("FizzBuzz");
            current++;
            turn = getNextTurn(current);
            notifyAll();
        }
    }

    public synchronized void number() throws InterruptedException {
        while (current <= n) {
            while (current <= n && turn != 4) {
                wait();
            }

            if (current > n) {
                break;
            }

            System.out.println(current);
            current++;
            turn = getNextTurn(current);
            notifyAll();
        }
    }

    private int getNextTurn(int num) {

        if (num > n) {
            return -1;
        }

        if (num % 15 == 0) {
            return 3;
        } else if (num % 15 == 5) {
            return 2;
        } else if (num % 15 == 3) {
            return 1;
        } else {
            return 4;
        }
    }
}
