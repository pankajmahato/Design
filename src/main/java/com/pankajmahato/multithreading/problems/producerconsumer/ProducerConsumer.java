package com.pankajmahato.multithreading.problems.producerconsumer;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {

    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;

    public ProducerConsumer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void produce(int item) throws InterruptedException {
        while (queue.size() == capacity) {
            System.out.println("Queue is full. Producer is waiting");
            wait();
        }

        queue.add(item);
        System.out.println("Producer produced item: " + item + " | Queue size: " + queue.size());
        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.size() == 0) {
            System.out.println("Queue is empty. Consumer is waiting");
            wait();
        }

        int item = queue.poll();
        System.out.println("Consumer consumed item: " + item + " | Queue size: " + queue.size());
        notifyAll();
        
        return item;
    }
}
