package com.pankajmahato.designpatterns.mediator;

public abstract class ChatUser {

    protected final ChatMediator mediator;
    protected final String name;

    public ChatUser(ChatMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void sendMessage(String message);

    public abstract void receiveMessage(String message, String sender);
}
