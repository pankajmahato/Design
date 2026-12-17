package com.pankajmahato.lld.ratelimiter.model;

public class RateLimitPolicy {

    private long capacity;
    private long refillTokensPerInterval;
    private long refillIntervalMillis;

    public RateLimitPolicy(long capacity, long refillTokensPerInterval, long refillIntervalMillis) {

        if (capacity <= 0 || refillTokensPerInterval <= 0 || refillIntervalMillis <= 0) {
            throw new IllegalArgumentException("Rate Limit Policy must always be positive");
        }

        this.capacity = capacity;
        this.refillTokensPerInterval = refillTokensPerInterval;
        this.refillIntervalMillis = refillIntervalMillis;
    }

    public long getCapacity() {
        return capacity;
    }

    public long getRefillTokensPerInterval() {
        return refillTokensPerInterval;
    }

    public long getRefillIntervalMillis() {
        return refillIntervalMillis;
    }
}
