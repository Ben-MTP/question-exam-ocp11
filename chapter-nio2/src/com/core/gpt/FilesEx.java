package com.core.gpt;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 */
public class FilesEx {
    public static void main(String[] args) {
//        Path filePath = Paths.get("chapter-nio2/data/data.txt");
        Path filePath = Paths.get("D:\\manhkm\\java-feature\\question-exam\\chapter-nio2\\data\\data.txt");

        if (Files.exists(filePath)) {
            System.out.println("File exists!");
        } else {
            System.out.println("File does not exist....");
        }
    }
}
