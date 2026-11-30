package com.pankajmahato.designpatterns.command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class RemoteControl {

    private final Map<Integer, Command> commands = new HashMap<>();
    private final Deque<Command> history = new ArrayDeque<>();

    public void setCommand(int slot, Command command) {
        commands.put(slot, command);
    }

    public void pressButton(int slot) {
        Command command = commands.get(slot);
        if (command == null) {
            System.out.println("Command not available");
            return;
        }
        command.execute();
        history.push(command);
    }

    public void undoButton() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo");
            return;
        }

        history.pop().undo();
    }
}
