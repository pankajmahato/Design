package com.pankajmahato.designpatterns.mediator;

public interface ChatMediator {

    void sendMessage(String message, ChatUser sender);

    void addUser(ChatUser user);
}
