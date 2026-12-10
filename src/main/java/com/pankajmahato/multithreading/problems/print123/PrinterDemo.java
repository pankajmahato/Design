package com.pankajmahato.multithreading.problems.print123;

/*

Problem Statement
Create three threads that print numbers in sequence:

Thread 1: Prints only 1, 4, 7, ...
Thread 2: Prints only 2, 5, 8, ...
Thread 3: Prints only 3, 6, 9, ...
The output should be in perfect sequence: 1, 2, 3, 4, 5, 6, ...

*/
public class PrinterDemo {

    public static void main(String[] args) {
        SharedPrinter sharedPrinter = new SharedPrinter();

        int maxNumber = 10;

        Thread t1 = new Thread(new Task(sharedPrinter, 0, maxNumber), "Thread-1");
        Thread t2 = new Thread(new Task(sharedPrinter, 1, maxNumber), "Thread-2");
        Thread t3 = new Thread(new Task(sharedPrinter, 2, maxNumber), "Thread-3");

        t1.start();
        t2.start();
        t3.start();
    }
}
