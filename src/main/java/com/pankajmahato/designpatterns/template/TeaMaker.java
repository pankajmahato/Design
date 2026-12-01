package com.pankajmahato.designpatterns.template;

public class TeaMaker extends BeverageMaker {
    @Override
    public void brew() {
        System.out.println("Brewing Tea");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding Lemon");
    }
}
