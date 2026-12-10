package com.pankajmahato.multithreading.problems.diningphilosophers;

import java.util.Random;

public class Philosopher implements Runnable {

    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private final Random random = new Random();

    public Philosopher(int id, Fork leftFork, Fork rightFork) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
    }

    @Override
    public void run() {
        try {
            while (true) {
                think();
                eat();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void think() throws InterruptedException {
        System.out.println("Philosopher " + id + " is thinking.");
        Thread.sleep(random.nextInt(1000));
    }

    private void eat() throws InterruptedException {
        // Acquire forks in order to prevent deadlock

        synchronized (leftFork) {
            System.out.println("Philosopher " + id + " picked left fork " + leftFork.getId());

            synchronized (rightFork) {
                System.out.println("Philosopher " + id + " picked right fork " + rightFork.getId());
                System.out.println("Philosopher " + id + " is eating");
                Thread.sleep(random.nextInt(1000));
            }

            System.out.println("Philosopher " + id + " put down right fork " + rightFork.getId());
        }

        System.out.println("Philosopher " + id + " put down left fork " + leftFork.getId());
    }
}
