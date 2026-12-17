package com.pankajmahato.lld.ratelimiter.model;

import java.util.concurrent.atomic.AtomicLong;

public class FakeClock implements Clock {

    private final AtomicLong millis;

    public FakeClock(long initialMillis) {
        this.millis = new AtomicLong(initialMillis);
    }

    @Override
    public long currentTimeMillis() {
        return millis.get();
    }

    public long advanceMillis(long deltaMillis) {
        if (deltaMillis < 0) {
            throw new IllegalArgumentException("deltaMillis must be non-negative");
        }
        return millis.addAndGet(deltaMillis);
    }
}
