package com.pankajmahato.designpatterns.flyweight;

import java.util.HashMap;
import java.util.Map;

public class TreeTypeFactory {

    private static final Map<String, TreeType> treeTypes = new HashMap<>();

    public static TreeType getTreeType(String species, String color, String barkTexture) {

        String key = species + "|" + color + "|" + barkTexture;
        return treeTypes.computeIfAbsent(key, k -> new ForestTreeType(species, color, barkTexture));
    }

    public static int getCount() {
        return treeTypes.size();
    }
}
