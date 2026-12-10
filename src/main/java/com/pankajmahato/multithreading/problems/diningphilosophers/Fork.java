package com.pankajmahato.multithreading.problems.diningphilosophers;

public class Fork {

    private int id;

    public Fork(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
