package com.pankajmahato.designpatterns.state;

public class InReviewState implements DocumentState {

    @Override
    public void publish(DocumentContext documentContext) {
        System.out.println("Review approved. Publishing document");
        documentContext.setDocumentState(new PublishedState());
    }

    @Override
    public void reject(DocumentContext documentContext) {
        System.out.println("Review rejected. Moving to Draft state");
        documentContext.setDocumentState(new DraftState());
    }

    @Override
    public String name() {
        return "IN_REVIEW";
    }
}
