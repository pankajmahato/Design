package com.pankajmahato.designpatterns.chainofresponsibility;

public class Level2Support extends SupportHandler {
    @Override
    public boolean canHandle(String severity) {
        return "MEDIUM".equals(severity);
    }

    @Override
    public void process(String severity, String issue) {

        System.out.println("Level 2 Support resolved [" + severity + "]: " + issue);
    }
}
