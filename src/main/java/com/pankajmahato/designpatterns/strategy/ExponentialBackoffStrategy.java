package com.pankajmahato.designpatterns.strategy;

public class ExponentialBackoffStrategy implements BackoffStrategy {

    private final long baseDelayMs;
    private final long maxDelayMs;
    private final long maxAttempt = 30;

    public ExponentialBackoffStrategy(long baseDelayMs, long maxDelayMs) {
        this.baseDelayMs = baseDelayMs;
        this.maxDelayMs = maxDelayMs;
    }

    @Override
    public long nextDelayMs(int attempt) {
        long delayMs = baseDelayMs * (1L << Math.min(attempt, maxAttempt));
        return Math.min(delayMs, maxDelayMs);
    }
}
