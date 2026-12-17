package com.pankajmahato.lld.ratelimiter.ratelimiters;

import com.pankajmahato.lld.ratelimiter.model.Clock;
import com.pankajmahato.lld.ratelimiter.model.RateLimitDecision;

import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowRateLimiter implements RateLimiter {

    private final long maxRequestsPerWindow;
    private final long windowSizeMillis;
    private final Clock clock;
    private final ConcurrentHashMap<String, WindowState> windows = new ConcurrentHashMap<>();

    public FixedWindowRateLimiter(long maxRequestsPerWindow, long windowSizeMillis, Clock clock) {
        if (maxRequestsPerWindow <= 0 || windowSizeMillis <= 0) {
            throw new IllegalArgumentException("maxRequestsPerWindow must be > 0");
        }

        this.maxRequestsPerWindow = maxRequestsPerWindow;
        this.windowSizeMillis = windowSizeMillis;
        this.clock = clock;
    }

    @Override
    public RateLimitDecision tryAcquire(String key) {
        long now = clock.currentTimeMillis();
        long currentWindowStart = (now / windowSizeMillis) * windowSizeMillis;
        WindowState windowState = windows.computeIfAbsent(key, k -> new WindowState(currentWindowStart, 0));

        synchronized (windowState) {
            if (windowState.windowStartMillis != currentWindowStart) {
                windowState.windowStartMillis = currentWindowStart;
                windowState.count = 0;
            }
            if (windowState.count < maxRequestsPerWindow) {
                windowState.count++;
                return RateLimitDecision.allow(maxRequestsPerWindow - windowState.count);
            }

            long retryAfter = currentWindowStart + windowSizeMillis - now;
            return RateLimitDecision.reject(retryAfter);
        }
    }

    private static final class WindowState {

        private long windowStartMillis;
        private long count;

        public WindowState(long windowStartMillis, long count) {
            this.windowStartMillis = windowStartMillis;
            this.count = count;
        }
    }
}
