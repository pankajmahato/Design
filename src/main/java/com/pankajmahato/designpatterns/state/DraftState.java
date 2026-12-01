package com.pankajmahato.designpatterns.state;

public class DraftState implements DocumentState {

    @Override
    public void publish(DocumentContext documentContext) {
        System.out.println("Publishing Draft for review");
        documentContext.setDocumentState(new InReviewState());
    }

    @Override
    public void reject(DocumentContext documentContext) {
        System.out.println("Draft state cannot be rejected");
    }

    @Override
    public String name() {
        return "DRAFT";
    }
}
