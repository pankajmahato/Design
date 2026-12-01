package com.pankajmahato.designpatterns.strategy;

public class FixedBackOffStrategy implements BackoffStrategy {

    private final long delayMs;

    public FixedBackOffStrategy(long delayMs) {
        this.delayMs = delayMs;
    }

    @Override
    public long nextDelayMs(int attempt) {
        return delayMs;
    }
}
