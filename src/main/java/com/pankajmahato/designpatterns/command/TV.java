package com.pankajmahato.designpatterns.command;

public class TV {

    private final String room;
    private boolean on;
    private int channel = 1;

    public TV(String room) {
        this.room = room;
    }

    public void turnOn() {
        this.on = true;
        System.out.println(room + " TV is turned on for channel " + channel);
    }

    public void turnOff() {
        this.on = false;
        System.out.println(room + " TV is turned off");
    }

    public void setChannel(int channel) {
        this.channel = channel;
        System.out.println(room + " TV channel is changed to " + channel);
    }
}
