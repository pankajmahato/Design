package com.pankajmahato.designpatterns.visitor;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemNode {

    private final String name;

    private final List<FileSystemNode> files = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void add(FileSystemNode node) {
        files.add(node);
    }

    public List<FileSystemNode> getFiles() {
        return files;
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
        for (FileSystemNode node : files) {
            node.accept(visitor);
        }
    }
}
