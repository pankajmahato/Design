package com.pankajmahato.lld.ratelimiter.model;

public interface Clock {

    static Clock systemTimeMillis() {
        Clock clock = () -> System.currentTimeMillis();
        return clock;
    }

    long currentTimeMillis();
}
