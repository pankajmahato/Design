package com.pankajmahato.designpatterns.visitor;

public class TextFile implements FileSystemNode {

    private final String name;
    private final int sizeKb;

    public TextFile(String name, int sizeKb) {
        this.name = name;
        this.sizeKb = sizeKb;
    }

    public String getName() {
        return name;
    }

    public int getSizeKb() {
        return sizeKb;
    }

    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }
}
