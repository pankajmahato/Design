package com.pankajmahato.designpatterns.visitor;

public interface FileSystemNode {

    void accept(FileSystemVisitor visitor);
}
