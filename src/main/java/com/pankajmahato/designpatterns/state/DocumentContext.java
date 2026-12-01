package com.pankajmahato.designpatterns.state;

public class DocumentContext {

    private DocumentState documentState;

    public DocumentContext(DocumentState documentState) {
        this.documentState = documentState;
    }

    public void setDocumentState(DocumentState documentState) {
        this.documentState = documentState;
        System.out.println("Changed state to " + documentState.name());
    }

    public void publish() {
        documentState.publish(this);
    }

    public void reject() {
        documentState.reject(this);
    }
}
