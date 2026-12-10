package com.pankajmahato.multithreading.problems.print123;

public class Task implements Runnable {

    private SharedPrinter sharedPrinter;
    private int turn;
    private int maxNumber;

    public Task(SharedPrinter sharedPrinter, int turn, int maxNumber) {
        this.sharedPrinter = sharedPrinter;
        this.turn = turn;
        this.maxNumber = maxNumber;
    }

    @Override
    public void run() {
        int number = turn + 1;
        while (number <= maxNumber) {
            sharedPrinter.printNumber(number, turn, maxNumber);
            number += 3;
        }
    }
}
