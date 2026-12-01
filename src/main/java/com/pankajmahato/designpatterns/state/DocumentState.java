package com.pankajmahato.designpatterns.state;

public interface DocumentState {

    void publish(DocumentContext documentContext);

    void reject(DocumentContext documentContext);

    String name();
}
