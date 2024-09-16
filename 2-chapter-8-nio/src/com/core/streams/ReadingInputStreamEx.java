package com.core.streams;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author manhkm
 * @created 9/10/2024
 * @project question-exam
 * @description:
 */
public class ReadingInputStreamEx {
    public static void main(String[] args) {
        var reader = new BufferedReader(new InputStreamReader(System.in));
        String userInput = null;
        try {
            userInput = reader.readLine();
            System.out.println("You entered: " + userInput);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
