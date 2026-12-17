package com.pankajmahato.lld.ratelimiter.ratelimiters;

import com.pankajmahato.lld.ratelimiter.model.RateLimitDecision;

public interface RateLimiter {

    RateLimitDecision tryAcquire(String key);
}
