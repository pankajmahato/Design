package com.pankajmahato.lld.ratelimiter.ratelimiters;

import com.pankajmahato.lld.ratelimiter.model.Clock;
import com.pankajmahato.lld.ratelimiter.model.RateLimitDecision;
import com.pankajmahato.lld.ratelimiter.model.RateLimitPolicy;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowLogRateLimiter implements RateLimiter {

    private final RateLimitPolicy rateLimitPolicy;
    private final Clock clock;
    private final ConcurrentHashMap<String, Deque<Long>> timestampLogs = new ConcurrentHashMap<>();

    public SlidingWindowLogRateLimiter(RateLimitPolicy rateLimitPolicy, Clock clock) {
        this.rateLimitPolicy = rateLimitPolicy;
        this.clock = clock;
    }

    @Override
    public RateLimitDecision tryAcquire(String key) {
        long now = clock.currentTimeMillis();
        long windowStartExclusive = now - rateLimitPolicy.getRefillIntervalMillis();
        Deque<Long> timestamps = timestampLogs.computeIfAbsent(key, k -> new ArrayDeque<>());

        synchronized (timestamps) {
            while (!timestamps.isEmpty() && timestamps.peekFirst() <= windowStartExclusive) {
                timestamps.pollFirst();
            }

            if (timestamps.size() < rateLimitPolicy.getCapacity()) {
                timestamps.addLast(now);
                return RateLimitDecision.allow(rateLimitPolicy.getCapacity() - timestamps.size());
            }

            Long oldest = timestamps.peekLast();
            long retryAfter = oldest != null
                    ? oldest + rateLimitPolicy.getRefillIntervalMillis() - now
                    : rateLimitPolicy.getRefillIntervalMillis();
            return RateLimitDecision.reject(retryAfter);
        }
    }
}
