package com.pankajmahato.designpatterns.visitor;

public interface FileSystemVisitor {

    void visit(TextFile file);

    void visit(Folder folder);
}
