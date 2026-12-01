package com.pankajmahato.designpatterns.mediator;

public class MemberUser extends ChatUser {

    public MemberUser(ChatMediator mediator, String username) {
        super(mediator, username);
    }

    @Override
    public void sendMessage(String message) {
        System.out.println(super.name + " is sending message: " + message);
        super.mediator.sendMessage(message, this);
    }

    @Override
    public void receiveMessage(String message, String sender) {
        System.out.println(super.name + " received a message: " + message);
    }
}
