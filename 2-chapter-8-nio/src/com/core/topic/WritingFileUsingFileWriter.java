package com.core.topic;

import java.io.FileWriter;
import java.io.IOException;

/**
 * @author manhkm
 * @created 14/1/2025
 * @project question-exam
 * @description:
 */
public class WritingFileUsingFileWriter {
    public static void main(String[] args) {
        String PATH_FILE = "2-chapter-8-nio/data/example.txt";

        // B1: Create instance FileWriter:
        try (FileWriter writer = new FileWriter(PATH_FILE, true)) {

            // B2: Write data into file:
            writer.write("Hello, world!\n");
            writer.write("This is a file-writing example.\n");
            System.out.println("Data written to file successfully...");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
