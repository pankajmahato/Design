package com.pankajmahato.lld.ratelimiter.tier;

import com.pankajmahato.lld.ratelimiter.model.RateLimitDecision;
import com.pankajmahato.lld.ratelimiter.ratelimiters.RateLimiter;

import java.util.Map;
import java.util.Objects;

public class TieredRateLimiter implements RateLimiter {

    private final TierResolver tierResolver;
    private final Map<Tier, RateLimiter> tierRateLimiterMap;

    public TieredRateLimiter(TierResolver tierResolver, Map<Tier, RateLimiter> tierRateLimiterMap) {
        this.tierResolver = Objects.requireNonNull(tierResolver);
        Objects.requireNonNull(tierRateLimiterMap);
        if (!tierRateLimiterMap.containsKey(Tier.FREE) || !tierRateLimiterMap.containsKey(Tier.PREMIUM)) {
            throw new IllegalArgumentException("Tier must have free or premium");
        }
        this.tierRateLimiterMap = tierRateLimiterMap;
    }

    @Override
    public RateLimitDecision tryAcquire(String key) {
        Objects.requireNonNull(key);
        Tier tier = tierResolver.resolveTier(key);
        return tierRateLimiterMap.get(tier).tryAcquire(key);
    }
}
