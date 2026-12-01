package com.pankajmahato.designpatterns.state;

public class PublishedState implements DocumentState {
    @Override
    public void publish(DocumentContext documentContext) {
        System.out.println("Document has been published already");
    }

    @Override
    public void reject(DocumentContext documentContext) {
        System.out.println("Published document cannot be rejected");
    }

    @Override
    public String name() {
        return "PUBLISHED";
    }
}
