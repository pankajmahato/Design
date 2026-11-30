package com.pankajmahato.designpatterns.command;

public class Light {

    private final String location;
    private boolean on;

    public Light(String location) {
        this.location = location;
    }

    public void turnOn() {
        this.on = true;
        System.out.println(location + " light is turned on");
    }

    public void turnOff() {
        this.on = false;
        System.out.println(location + " light is turned off");
    }

}
