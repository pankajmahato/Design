package com.pankajmahato.lld.ratelimiter.factory;

import com.pankajmahato.lld.ratelimiter.model.Clock;
import com.pankajmahato.lld.ratelimiter.model.RateLimitPolicy;
import com.pankajmahato.lld.ratelimiter.ratelimiters.FixedWindowRateLimiter;
import com.pankajmahato.lld.ratelimiter.ratelimiters.LeakyBucketRateLimiter;
import com.pankajmahato.lld.ratelimiter.ratelimiters.RateLimiter;
import com.pankajmahato.lld.ratelimiter.ratelimiters.SlidingWindowLogRateLimiter;
import com.pankajmahato.lld.ratelimiter.ratelimiters.TokenBucketRateLimiter;
import com.pankajmahato.lld.ratelimiter.tier.Tier;
import com.pankajmahato.lld.ratelimiter.tier.TierPolicyRegistry;
import com.pankajmahato.lld.ratelimiter.tier.TierResolver;
import com.pankajmahato.lld.ratelimiter.tier.TieredRateLimiter;

import java.util.EnumMap;
import java.util.Map;

public class RateLimiterFactory {

    static RateLimiter createRateLimiter(Algorithm algorithm, RateLimitPolicy rateLimitPolicy, Clock clock) {
        switch (algorithm) {
            case TOKEN_BUCKET:
                return new TokenBucketRateLimiter(rateLimitPolicy, clock);
            case FIXED_WINDOW:
                return new FixedWindowRateLimiter(rateLimitPolicy.getCapacity(), rateLimitPolicy.getRefillIntervalMillis(), clock);
            case SLIDING_WINDOW_LOG:
                return new SlidingWindowLogRateLimiter(rateLimitPolicy, clock);
            case LEAKY_BUCKET:
                return new LeakyBucketRateLimiter(rateLimitPolicy, clock);
            default:
                throw new IllegalArgumentException();
        }
    }

    public static RateLimiter createTiered(Algorithm algorithm, TierPolicyRegistry tierPolicyRegistry, TierResolver tierResolver, Clock clock) {
        Map<Tier, RateLimiter> perTier = new EnumMap<>(Tier.class);
        for (Tier tier : Tier.values()) {
            perTier.put(tier, createRateLimiter(algorithm, tierPolicyRegistry.getPolicy(tier), clock));
        }

        return new TieredRateLimiter(tierResolver, perTier);
    }
}
