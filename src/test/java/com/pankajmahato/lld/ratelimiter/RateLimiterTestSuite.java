package com.pankajmahato.lld.ratelimiter;

import com.pankajmahato.lld.ratelimiter.factory.Algorithm;
import com.pankajmahato.lld.ratelimiter.factory.RateLimiterFactory;
import com.pankajmahato.lld.ratelimiter.model.FakeClock;
import com.pankajmahato.lld.ratelimiter.model.RateLimitPolicy;
import com.pankajmahato.lld.ratelimiter.ratelimiters.FixedWindowRateLimiter;
import com.pankajmahato.lld.ratelimiter.ratelimiters.LeakyBucketRateLimiter;
import com.pankajmahato.lld.ratelimiter.ratelimiters.RateLimiter;
import com.pankajmahato.lld.ratelimiter.ratelimiters.SlidingWindowLogRateLimiter;
import com.pankajmahato.lld.ratelimiter.ratelimiters.TokenBucketRateLimiter;
import com.pankajmahato.lld.ratelimiter.tier.Tier;
import com.pankajmahato.lld.ratelimiter.tier.TierPolicyRegistry;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RateLimiterTestSuite {

    private static void runConcurrent(int threads, int tasks, Callable<Void> action)
            throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(threads);
        CountDownLatch gate = new CountDownLatch(1);
        try {
            Future<?>[] futures = new Future<?>[tasks];
            for (int i = 0; i < tasks; i++) {
                futures[i] = executor.submit(() -> {
                    gate.await();
                    return action.call();
                });
            }
            gate.countDown();
            for (Future<?> f : futures) {
                f.get();
            }
        } finally {
            executor.shutdown();
            assertTrue(executor.awaitTermination(5, TimeUnit.SECONDS));
        }
    }

    @Test
    void concurrentTokenBucketEnforcesExactCapacity() throws Exception {
        FakeClock clock = new FakeClock(10_000L);
        RateLimiter limiter = new TokenBucketRateLimiter(new RateLimitPolicy(5, 5, 10_000L), clock);
        AtomicInteger allowed = new AtomicInteger();

        runConcurrent(16, 80, () -> {
            if (limiter.tryAcquire("client_1").allowed()) {
                allowed.incrementAndGet();
            }
            return null;
        });

        assertEquals(5, allowed.get());
        assertFalse(limiter.tryAcquire("client_1").allowed());

        clock.advanceMillis(10_000L);
        assertTrue(limiter.tryAcquire("client_1").allowed());
    }

    @Test
    void fixedWindowSlidingLogLeakyAndTiersWorkAsExpected() throws Exception {
        FakeClock clock = new FakeClock(20_000L);

        RateLimiter fixed = new FixedWindowRateLimiter(2, 1_000L, clock);
        assertTrue(fixed.tryAcquire("fw").allowed());
        assertTrue(fixed.tryAcquire("fw").allowed());
        assertFalse(fixed.tryAcquire("fw").allowed());
        clock.advanceMillis(1_000L);
        assertTrue(fixed.tryAcquire("fw").allowed());

        RateLimiter log = new SlidingWindowLogRateLimiter(new RateLimitPolicy(2, 2, 1_000L), clock);
        assertTrue(log.tryAcquire("sw").allowed());
        clock.advanceMillis(600L);
        assertTrue(log.tryAcquire("sw").allowed());
        assertFalse(log.tryAcquire("sw").allowed());
        clock.advanceMillis(401L); // first request at t=20_000 is now outside 1,000 ms window
        assertTrue(log.tryAcquire("sw").allowed());

        RateLimiter leaky = new LeakyBucketRateLimiter(new RateLimitPolicy(2, 1, 500L), clock);
        assertTrue(leaky.tryAcquire("lb").allowed());
        assertTrue(leaky.tryAcquire("lb").allowed());
        assertFalse(leaky.tryAcquire("lb").allowed());
        clock.advanceMillis(500L);
        assertTrue(leaky.tryAcquire("lb").allowed());

        Map<String, Tier> userTiers = new ConcurrentHashMap<>();
        userTiers.put("u1", Tier.FREE);
        TierPolicyRegistry registry = new TierPolicyRegistry(Map.of(
                Tier.FREE, new RateLimitPolicy(1, 1, 5_000L),
                Tier.PREMIUM, new RateLimitPolicy(3, 3, 5_000L)
        ));
        RateLimiter tiered = RateLimiterFactory.createTiered(
                Algorithm.TOKEN_BUCKET,
                registry,
                k -> userTiers.getOrDefault(k, Tier.FREE),
                clock
        );
        assertTrue(tiered.tryAcquire("u1").allowed());
        assertFalse(tiered.tryAcquire("u1").allowed());
        userTiers.put("u1", Tier.PREMIUM);
        assertTrue(tiered.tryAcquire("u1").allowed());
    }
}