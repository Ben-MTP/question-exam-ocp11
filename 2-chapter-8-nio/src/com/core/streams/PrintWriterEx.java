package com.core.streams;

import java.io.*;

/**
 * @author manhkm
 * @created 9/10/2024
 * @project question-exam
 * @description:
 */
public class PrintWriterEx {
    public static void main(String[] args) {
        String pathFile = "2-chapter-8-nio/data/zoo.log";
        File source = new File(pathFile);
        try (var out = new PrintWriter(new BufferedWriter(new FileWriter(source)))) {
            out.print("Today's weather is: ");
            out.println("Sunny");
            out.print("Today's temperature at the zoo is: ");
            out.print(1 / 3.0);
            out.println('C');
            out.format("It has rained %5.2f inches this year %d", 10.2, 2021);
            out.println();
            out.printf("It may rain %s more inches this year", 1.2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
