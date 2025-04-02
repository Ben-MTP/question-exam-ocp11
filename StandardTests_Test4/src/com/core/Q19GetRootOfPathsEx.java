package com.core;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 19/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q19GetRootOfPathsEx {
//    static Path p1 = Paths.get("c:\\main\\project\\Starter.java");
    static Path p1 = Paths.get("main\\a\\b\\c\\project\\Starter.java");

    private static String getRoot() {
        String root = p1.getRoot().toString();
        return root;
    }

    public static void main(String[] args) {
        System.out.println(getRoot());
    }
}
