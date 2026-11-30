package com.pankajmahato.designpatterns.chainofresponsibility;

public abstract class SupportHandler {

    private SupportHandler nextHandler;

    public SupportHandler setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public void handle(String severity, String issue) {

        if (canHandle(severity)) {
            process(severity, issue);
        } else if (nextHandler != null) {
            nextHandler.handle(severity, issue);
        } else {
            System.out.println("Can't handle ticket with severity: " + severity + " issue: " + issue);
        }
    }

    public abstract boolean canHandle(String severity);

    public abstract void process(String severity, String issue);
}
