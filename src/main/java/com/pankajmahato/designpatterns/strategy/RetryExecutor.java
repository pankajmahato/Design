package com.pankajmahato.designpatterns.strategy;

public class RetryExecutor {

    private BackoffStrategy backoffStrategy;

    public RetryExecutor(BackoffStrategy backoffStrategy) {
        this.backoffStrategy = backoffStrategy;
    }

    public void setBackoffStrategy(BackoffStrategy backoffStrategy) {
        this.backoffStrategy = backoffStrategy;
    }

    public void printSchedule(int maxAttempts) {
        for (int i = 0; i < maxAttempts; i++) {
            System.out.println("Attempt " + (i + 1) + " delay: " + backoffStrategy.nextDelayMs(i) + "ms");
        }
    }
}
