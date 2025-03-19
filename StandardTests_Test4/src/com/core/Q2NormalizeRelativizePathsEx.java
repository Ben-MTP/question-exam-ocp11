package com.core;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 18/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q2NormalizeRelativizePathsEx {
    public static void main(String[] args) {
        Path p1 = Paths.get("photo\\..\\beaches\\.\\calangute\\a.txt");
        Path p2 = p1.normalize();
        Path p3 = p1.relativize(p2);
        Path p4 = p2.relativize(p1);

        System.out.println(
                p1.getNameCount()+" "+p2.getNameCount()+" "+
                        p3.getNameCount()+" "+p4.getNameCount());
    }
}
