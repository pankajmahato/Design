package com.pankajmahato.designpatterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class GroupChatMediator implements ChatMediator {

    private List<ChatUser> users = new ArrayList<>();

    @Override
    public void sendMessage(String message, ChatUser sender) {
        for (ChatUser user : users) {
            if (user != sender) {
                user.receiveMessage(message, sender.getName());
            }
        }
    }

    @Override
    public void addUser(ChatUser user) {
        users.add(user);
    }
}
