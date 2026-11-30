package com.pankajmahato.designpatterns.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Runner {

    public static void main(String[] args) {
        List<TreeInstance> forest = new ArrayList<>();

        forest.add(new TreeInstance(10, 20, TreeTypeFactory.getTreeType("Oak", "Green", "Ridged")));
        forest.add(new TreeInstance(15, 25, TreeTypeFactory.getTreeType("Oak", "Green", "Ridged")));
        forest.add(new TreeInstance(40, 13, TreeTypeFactory.getTreeType("Pine", "DarkGreen", "Scaly")));
        forest.add(new TreeInstance(30, 70, TreeTypeFactory.getTreeType("Oak", "Green", "Ridged")));

        for (TreeInstance tree : forest) {
            tree.render();
        }

        System.out.println("Total: " + forest.size());
        System.out.println("Unique: " + TreeTypeFactory.getCount());
    }
}
