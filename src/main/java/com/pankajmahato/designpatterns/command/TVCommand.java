package com.pankajmahato.designpatterns.command;

public class TVCommand implements Command {

    private final TV tv;
    private final int newChannel;
    private int previousChannel;

    public TVCommand(TV tv, int newChannel) {
        this.tv = tv;
        this.newChannel = newChannel;
    }

    @Override
    public void execute() {
        tv.turnOn();
        tv.setChannel(newChannel);
    }

    @Override
    public void undo() {
        tv.setChannel(previousChannel > 0 ? previousChannel : 1);
    }
}
