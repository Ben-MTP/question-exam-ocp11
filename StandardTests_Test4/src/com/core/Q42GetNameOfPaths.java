package com.core;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 27/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q42GetNameOfPaths {
    static Path p1 = Paths.get("c:\\main\\project\\Starter.java");

    public static String getData() {
        String data = p1.getName(-1).toString();
        return data;
    }

    public static void main(String[] args) {
        System.out.println(getData());
    }
}
