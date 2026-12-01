package com.pankajmahato.designpatterns.visitor;

public class Runner {

    public static void main(String[] args) {

        Folder root = new Folder("src");
        root.add(new TextFile("App.java", 150));
        root.add(new TextFile("README.md", 100));

        Folder subFolder = new Folder("util");
        subFolder.add(new TextFile("Util.java", 350));
        root.add(subFolder);

        TreePrinterVisitor treePrinterVisitor = new TreePrinterVisitor();
        root.accept(treePrinterVisitor);

        DiskUsageVisitor diskUsageVisitor = new DiskUsageVisitor();
        root.accept(diskUsageVisitor);

        System.out.println("Total disk usage: " + diskUsageVisitor.getTotalSizeKb() + " KB");
    }
}
