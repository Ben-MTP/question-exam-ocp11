package com.core.path;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 17/1/2025
 * @project question-exam
 * @description:
 */
public class CheckLastModifiedTimeEx {
    public static void main(String[] args) {
        try {
            final Path path = Paths.get("chapter-nio2/data/data.txt");
            System.out.println("Last ModifiedTime: " + Files.getLastModifiedTime(path).toMillis() + " millis");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
