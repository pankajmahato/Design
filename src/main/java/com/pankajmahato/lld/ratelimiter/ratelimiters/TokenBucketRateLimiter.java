package com.pankajmahato.lld.ratelimiter.ratelimiters;

import com.pankajmahato.lld.ratelimiter.model.Clock;
import com.pankajmahato.lld.ratelimiter.model.RateLimitDecision;
import com.pankajmahato.lld.ratelimiter.model.RateLimitPolicy;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketRateLimiter implements RateLimiter {

    private final RateLimitPolicy rateLimitPolicy;
    private final Clock clock;
    private final ConcurrentHashMap<String, Bucket> buckets = new ConcurrentHashMap<>();

    public TokenBucketRateLimiter(RateLimitPolicy rateLimitPolicy, Clock clock) {
        this.rateLimitPolicy = rateLimitPolicy;
        this.clock = clock;
    }

    @Override
    public RateLimitDecision tryAcquire(String key) {
        Objects.requireNonNull(key, "Key cannot be null");
        long now = clock.currentTimeMillis();
        Bucket bucket = buckets.computeIfAbsent(key, k -> new Bucket(rateLimitPolicy.getCapacity(), now));

        synchronized (bucket) {
            bucket.refill(now, rateLimitPolicy);

            if (bucket.tokens >= 1) {
                bucket.tokens--;
                return RateLimitDecision.allow(bucket.tokens);
            }

            long needed = 1 - bucket.tokens;
            long tokensPerMillis = rateLimitPolicy.getRefillTokensPerInterval() / rateLimitPolicy.getRefillIntervalMillis();
            long remainingInInterval = Math.max(0L, rateLimitPolicy.getRefillIntervalMillis() - (now - bucket.lastRefillMillis));
            long computedWait = (long) Math.ceil((double) needed / tokensPerMillis);
            return RateLimitDecision.reject(Math.max(computedWait, remainingInInterval));
        }
    }

    private static final class Bucket {
        private long tokens;
        private long lastRefillMillis;

        public Bucket(long initialTokens, long lastRefillMillis) {
            this.tokens = initialTokens;
            this.lastRefillMillis = lastRefillMillis;
        }

        private void refill(long nowMillis, RateLimitPolicy rateLimitPolicy) {
            if (nowMillis <= lastRefillMillis) {
                return;
            }

            long elapsedMillis = nowMillis - lastRefillMillis;
            long generated = (long) ((double) elapsedMillis / rateLimitPolicy.getRefillIntervalMillis() * rateLimitPolicy.getRefillTokensPerInterval());
            if (generated > 0L) {
                tokens = Math.min(rateLimitPolicy.getCapacity(), tokens + generated);
                lastRefillMillis = nowMillis;
            }
        }
    }
}
