package com.pankajmahato.lld.ratelimiter.tier;

public interface TierResolver {
    Tier resolveTier(String key);
}
