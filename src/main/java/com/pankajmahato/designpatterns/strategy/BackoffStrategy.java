package com.pankajmahato.designpatterns.strategy;

public interface BackoffStrategy {

    long nextDelayMs(int attempt);
}
