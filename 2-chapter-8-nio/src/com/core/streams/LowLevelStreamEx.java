package com.core.streams;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * @author manhkm
 * @created 9/10/2024
 * @project question-exam
 * @description:
 */
public class LowLevelStreamEx {
    public static void main(String[] args) {
        String pathFile = "2-chapter-8-nio/data/data.txt";
        try (var br = new BufferedReader(new FileReader(pathFile))) {
            String line;
            while ((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
