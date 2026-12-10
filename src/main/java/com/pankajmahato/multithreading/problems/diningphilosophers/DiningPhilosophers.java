package com.pankajmahato.multithreading.problems.diningphilosophers;

/*

Problem Statement
The Dining Philosophers Problem is a classical synchronization challenge that illustrates resource deadlock and starvation scenarios.

Setup:

Five philosophers sit around a circular table
Five forks are placed between them (shared resources)
Each philosopher alternates between thinking and eating
A philosopher needs both adjacent forks to eat
Challenge: Design a solution that prevents deadlock where all philosophers grab one fork and wait indefinitely for the second.

*/
public class DiningPhilosophers {

    public static void main(String[] args) {
        Fork[] forks = new Fork[5];

        Philosopher[] philosophers = new Philosopher[5];

        for (int i = 0; i < 5; i++) {
            forks[i] = new Fork(i);
        }

        // Create philosophers with asymmetric fork ordering for the last one
        for (int i = 0; i < 4; i++) {
            philosophers[i] = new Philosopher(i, forks[i], forks[i + 1]);
        }

        // Last philosopher picks right fork first to break circular wait
        philosophers[4] = new Philosopher(4, forks[0], forks[4]);

        // Start all philosopher threads
        for (int i = 0; i < 5; i++) {
            new Thread(philosophers[i]).start();
        }
    }
}
