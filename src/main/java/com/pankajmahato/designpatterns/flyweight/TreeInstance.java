package com.pankajmahato.designpatterns.flyweight;

public class TreeInstance {

    private final int x;
    private final int y;
    private final TreeType treeType;

    public TreeInstance(int x, int y, TreeType treeType) {
        this.x = x;
        this.y = y;
        this.treeType = treeType;
    }

    public void render() {
        treeType.render(x, y);
    }
}
