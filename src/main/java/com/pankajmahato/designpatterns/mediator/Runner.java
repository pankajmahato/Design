package com.pankajmahato.designpatterns.mediator;

public class Runner {

    public static void main(String[] args) {
        ChatMediator mediator = new GroupChatMediator();

        ChatUser alice = new MemberUser(mediator, "Alice");
        ChatUser bob = new MemberUser(mediator, "Bob");
        ChatUser charlie = new MemberUser(mediator, "Charlie");

        mediator.addUser(alice);
        mediator.addUser(bob);
        mediator.addUser(charlie);

        alice.sendMessage("Hello from Alice");
        bob.sendMessage("Hello from Bob");
        charlie.sendMessage("Hello from Charlie");
    }
}
