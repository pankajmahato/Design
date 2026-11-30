package com.pankajmahato.designpatterns.chainofresponsibility;

public class Level3Support extends SupportHandler {
    @Override
    public boolean canHandle(String severity) {
        return "HIGH".equals(severity) || "CRITICAL".equals(severity);
    }

    @Override
    public void process(String severity, String issue) {

        System.out.println("Level 3 Support resolved [" + severity + "]: " + issue);
    }
}
