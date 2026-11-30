package com.pankajmahato.designpatterns.chainofresponsibility;

public class Runner {

    public static void main(String[] args) {

        SupportHandler supportHandlerChain = new Level1Support();
        supportHandlerChain.setNextHandler(new Level2Support())
                .setNextHandler(new Level3Support());

        supportHandlerChain.handle("LOW", "Password reset");
        supportHandlerChain.handle("MEDIUM", "Dashboard reports issue");
        supportHandlerChain.handle("HIGH", "Service down");
        supportHandlerChain.handle("CRITICAL", "Database connection error");
        supportHandlerChain.handle("UNKNOWN", "Unclassified alert");
    }
}
