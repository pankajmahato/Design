package com.pankajmahato.lld.ratelimiter.tier;

import com.pankajmahato.lld.ratelimiter.model.RateLimitPolicy;

import java.util.Map;

public class TierPolicyRegistry {

    private final Map<Tier, RateLimitPolicy> policies;

    public TierPolicyRegistry(Map<Tier, RateLimitPolicy> policies) {

        if (!policies.containsKey(Tier.FREE) || !policies.containsKey(Tier.PREMIUM)) {
            throw new IllegalArgumentException("Registry must define " + Tier.FREE + " or " + Tier.PREMIUM + " policies");
        }
        this.policies = Map.copyOf(policies);
    }

    public RateLimitPolicy getPolicy(Tier tier) {
        return policies.get(tier);
    }
}
