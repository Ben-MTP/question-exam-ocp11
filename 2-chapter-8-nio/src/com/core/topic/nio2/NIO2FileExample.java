package com.core.topic.nio2;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 14/1/2025
 * @project question-exam
 * @description:
 */
public class NIO2FileExample {
    public static void main(String[] args) {
        Path filePath = Paths.get("2-chapter-8-nio/data/nio_example.txt");

        try {
            // Create a new file:
            Files.write(filePath, "Hello, NIO.2!!".getBytes(StandardCharsets.UTF_8));
            System.out.println("File created and written");

            // Reading file:
            String content = Files.readString(filePath);
            System.out.println("File content: " + content);

            // Delete file:
            // Files.delete(filePath);
            // System.out.println("File deleted...");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
