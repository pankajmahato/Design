package com.pankajmahato.lld.ratelimiter.model;

public class RateLimitDecision {

    public boolean allowed;
    private long remainingTokens;
    private long retryAfterMillis;

    private RateLimitDecision(boolean allowed, long remainingTokens, long retryAfterMillis) {
        this.allowed = allowed;
        this.remainingTokens = remainingTokens;
        this.retryAfterMillis = retryAfterMillis;
    }

    public static RateLimitDecision allow(long remainingTokens) {
        return new RateLimitDecision(true, Math.max(0L, remainingTokens), 0L);
    }

    public static RateLimitDecision reject(long retryAfterMillis) {
        return new RateLimitDecision(false, 0, Math.max(1L, retryAfterMillis));
    }

    public boolean allowed() {
        return allowed;
    }

    public long getRemainingTokens() {
        return remainingTokens;
    }

    public long getRetryAfterMillis() {
        return retryAfterMillis;
    }
}
