package com.pankajmahato.designpatterns.template;

public class CoffeeMaker extends BeverageMaker {
    @Override
    public void brew() {
        System.out.println("Brewing Coffee");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding sugar and milk");
    }
}
