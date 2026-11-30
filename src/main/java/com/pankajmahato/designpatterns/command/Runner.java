package com.pankajmahato.designpatterns.command;

public class Runner {

    public static void main(String[] args) {

        Light livingRoomLight = new Light("Living Room");
        TV livingRoomTv = new TV("Living Room");

        RemoteControl livingRoomRemoteControl = new RemoteControl();
        livingRoomRemoteControl.setCommand(1, new LightCommand(livingRoomLight));
        livingRoomRemoteControl.setCommand(2, new TVCommand(livingRoomTv, 101));

        livingRoomRemoteControl.pressButton(1);
        livingRoomRemoteControl.pressButton(2);
        livingRoomRemoteControl.undoButton();
        livingRoomRemoteControl.undoButton();
    }
}
