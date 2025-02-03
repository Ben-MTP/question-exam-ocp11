package com.core.gpt;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 */
public class PathExample {
    public static void main(String[] args) {
        String pathFile = "D:\\manhkm\\java-feature\\question-exam\\chapter-nio2\\data\\data.txt";
        Path path = Paths.get(pathFile);

        System.out.println("Path: " + path);
        System.out.println("File name: " + path.getFileName());
        System.out.println("Parent: " + path.getParent());
        System.out.println("Root: " + path.getRoot());
    }
}
