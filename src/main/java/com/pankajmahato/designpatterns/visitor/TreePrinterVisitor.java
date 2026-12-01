package com.pankajmahato.designpatterns.visitor;

public class TreePrinterVisitor implements FileSystemVisitor {

    @Override
    public void visit(TextFile file) {
        System.out.println("File: " + file.getName() + " (" + file.getSizeKb() + " KB)");
    }

    @Override
    public void visit(Folder folder) {
        System.out.println("Folder: " + folder.getName());
    }
}
