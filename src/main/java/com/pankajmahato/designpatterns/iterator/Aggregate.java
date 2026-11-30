package com.pankajmahato.designpatterns.iterator;

public interface Aggregate<T> {

    Iterator<T> getIterator();
}
