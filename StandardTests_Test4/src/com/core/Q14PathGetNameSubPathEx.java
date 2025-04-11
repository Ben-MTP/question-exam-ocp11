package com.core;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 19/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q14PathGetNameSubPathEx {

    static Path p1 = Paths.get("c:\\a\\b\\c");

    public static String getValue() {
        String x = p1.getName(1).toString();
        String y = p1.subpath(1, 2).toString();
        return x + " : " + y;
    }

    public static void main(String[] args) {
        System.out.println(getValue());
    }
}
