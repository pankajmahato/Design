package com.pankajmahato.designpatterns.visitor;

public class DiskUsageVisitor implements FileSystemVisitor {

    private int totalSizeKb = 0;

    @Override
    public void visit(TextFile file) {
        totalSizeKb += file.getSizeKb();
    }

    @Override
    public void visit(Folder folder) {
        totalSizeKb += 0;
    }

    public int getTotalSizeKb() {
        return totalSizeKb;
    }
}
