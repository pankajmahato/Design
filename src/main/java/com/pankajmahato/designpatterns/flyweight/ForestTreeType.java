package com.pankajmahato.designpatterns.flyweight;

public class ForestTreeType implements TreeType {

    private final String species;
    private final String color;
    private final String barkTexture;

    public ForestTreeType(String species, String color, String barkTexture) {
        this.species = species;
        this.color = color;
        this.barkTexture = barkTexture;
    }

    @Override
    public void render(int x, int y) {
        System.out.println("Rendering species: " + species + " [" + color + ", " + barkTexture + "] at (" + x + ", " + y + ")");
    }
}
