package com.pankajmahato.lld.ratelimiter.ratelimiters;

import com.pankajmahato.lld.ratelimiter.model.Clock;
import com.pankajmahato.lld.ratelimiter.model.RateLimitDecision;
import com.pankajmahato.lld.ratelimiter.model.RateLimitPolicy;

import java.util.concurrent.ConcurrentHashMap;

public class LeakyBucketRateLimiter implements RateLimiter {

    private final RateLimitPolicy rateLimitPolicy;
    private final Clock clock;
    private final ConcurrentHashMap<String, LeakyState> buckets = new ConcurrentHashMap<>();

    public LeakyBucketRateLimiter(RateLimitPolicy rateLimitPolicy, Clock clock) {
        this.rateLimitPolicy = rateLimitPolicy;
        this.clock = clock;
    }

    @Override
    public RateLimitDecision tryAcquire(String key) {
        long now = clock.currentTimeMillis();
        LeakyState state = buckets.computeIfAbsent(key, k -> new LeakyState(0, now));

        synchronized (state) {
            state.leak(now, rateLimitPolicy);
            if (state.level + 1 <= rateLimitPolicy.getCapacity()) {
                state.level++;
                long remaining = rateLimitPolicy.getCapacity() - state.level;
                return RateLimitDecision.allow(remaining);
            }

            long leakPerMillis = rateLimitPolicy.getRefillTokensPerInterval() / rateLimitPolicy.getRefillIntervalMillis();
            long overflowToClearOne = state.level + 1 - rateLimitPolicy.getCapacity();
            long retryAfter = (long) Math.ceil((double) overflowToClearOne / leakPerMillis);
            return RateLimitDecision.reject(retryAfter);
        }
    }

    private static final class LeakyState {

        private long level;
        private long lastLeakMillis;

        LeakyState(long level, long lastLeakMillis) {
            this.level = level;
            this.lastLeakMillis = lastLeakMillis;
        }

        private void leak(long nowMillis, RateLimitPolicy rateLimitPolicy) {
            if (nowMillis < lastLeakMillis) {
                return;
            }

            long elapsedMillis = nowMillis - lastLeakMillis;
            long leaked = elapsedMillis / rateLimitPolicy.getRefillIntervalMillis() * rateLimitPolicy.getRefillTokensPerInterval();
            if (leaked > 0) {
                level = Math.max(0, level - leaked);
                lastLeakMillis = nowMillis;
            }
        }
    }
}
