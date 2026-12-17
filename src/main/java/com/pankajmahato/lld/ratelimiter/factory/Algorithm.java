package com.pankajmahato.lld.ratelimiter.factory;

public enum Algorithm {

    TOKEN_BUCKET,
    FIXED_WINDOW,
    SLIDING_WINDOW_LOG,
    LEAKY_BUCKET
}
