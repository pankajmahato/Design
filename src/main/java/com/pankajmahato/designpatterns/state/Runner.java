package com.pankajmahato.designpatterns.state;

public class Runner {

    public static void main(String[] args) {

        DocumentContext documentContext = new DocumentContext(new DraftState());

        documentContext.reject();
        documentContext.publish();
        documentContext.reject();
        documentContext.publish();
        documentContext.reject();
        documentContext.reject();
        documentContext.publish();
        documentContext.publish();
        documentContext.publish();
    }
}
