package com.core.trywithresource;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class TryWithResourcesExample {

    //    public static final String PATH_FILE = "data/example.md";
    public static final String PATH_FILE = "chapter-exception-assertions-localization/data/example.md";

    public static void main(String[] args) {

        // Thực hiện đọc file và in ra nội dung của file:
        try (BufferedReader reader = new BufferedReader(new FileReader(PATH_FILE))) {
            long length = 0;
            long totalLine = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                length += line.length();
                totalLine++;
                System.out.println(line);
            }
            System.out.println("Read length: " + length);
            System.out.println("Total line: " + totalLine);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
