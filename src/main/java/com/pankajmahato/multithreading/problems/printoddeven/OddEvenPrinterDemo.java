package com.pankajmahato.multithreading.problems.printoddeven;

/*

Problem Statement
Use two threads to print numbers from 1 to N where:

Thread 1 prints odd numbers (1, 3, 5, ...)
Thread 2 prints even numbers (2, 4, 6, ...)
Numbers must be printed in sequential order

*/
public class OddEvenPrinterDemo {

    public static void main(String[] args) {

        OddEvenPrinter printer = new OddEvenPrinter(10);

        Thread evenThread = new Thread(() -> printer.printEven(), "Even Thread");
        Thread oddThread = new Thread(() -> printer.printOdd(), "Odd Thread");

        evenThread.start();
        oddThread.start();
    }
}
