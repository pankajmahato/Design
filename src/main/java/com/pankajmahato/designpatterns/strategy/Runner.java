package com.pankajmahato.designpatterns.strategy;

public class Runner {

    public static void main(String[] args) {

        RetryExecutor retryExecutor = new RetryExecutor(new FixedBackOffStrategy(1000));

        retryExecutor.printSchedule(5);

        System.out.println();
        System.out.println("Changing strategy to exponential");
        retryExecutor.setBackoffStrategy(new ExponentialBackoffStrategy(300, 10000));
        retryExecutor.printSchedule(5);
    }
}
