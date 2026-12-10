package com.pankajmahato.multithreading.problems.producerconsumer;

/*

Problem Statement
The Producer-Consumer problem demonstrates how multiple threads can safely share a bounded buffer without race conditions.

Scenario:

Shared queue with fixed capacity (e.g., 5 elements)
Producer threads add items when queue isn't full
Consumer threads remove items when queue isn't empty
Must prevent: overflow, underflow, and race conditions

*/
public class ProducerConsumerDemo {

    public static void main(String[] args) {
        ProducerConsumer producerConsumer = new ProducerConsumer(5);

        Thread producer = new Thread(new Producer(producerConsumer), "Producer");
        Thread consumer = new Thread(new Consumer(producerConsumer), "Consumer");

        producer.start();
        consumer.start();
    }
}
