package com.core.path;

import java.nio.file.Path;

/**
 * @author manhkm
 * @created 16/1/2025
 * @project question-exam
 * @description:
 */
public class PathEx {
    public static void main(String[] args) {
        Path path1 = Path.of("pandas", "cuddly.png");
        Path path2 = Path.of("c:", "zooinfo", "November");
        Path path3 = Path.of("/", "home", "zoodirectory");

        System.out.println(path1);
        System.out.println(path2);
        System.out.println(path3);
    }
}
