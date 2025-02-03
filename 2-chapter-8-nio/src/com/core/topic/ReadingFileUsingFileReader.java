package com.core.topic;

import java.io.FileReader;
import java.io.IOException;

/**
 * @author manhkm
 * @created 14/1/2025
 * @project question-exam
 * @description:
 */
public class ReadingFileUsingFileReader {
    public static void main(String[] args) {
        String PATH_FILE = "2-chapter-8-nio/data/example.txt";

        // B1: Create instance FileReader:
        try (FileReader reader = new FileReader(PATH_FILE)) {
            int character;

            // B2: Reading data of file:
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
