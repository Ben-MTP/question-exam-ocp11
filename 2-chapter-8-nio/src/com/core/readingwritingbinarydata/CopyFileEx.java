package com.core.readingwritingbinarydata;

import java.io.*;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 */
public class CopyFileEx {
    public static void main(String[] args) {
        File source = new File("2-chapter-8-nio/data/data.txt");
        File destin = new File("2-chapter-8-nio/data/dest.txt");

        copyFile(source, destin);
    }

    private static void copyFile(File source, File destin) {
        try (var in = new FileInputStream(source); var out = new FileOutputStream(destin)) {
            int b;
            while ((b = in.read()) != -1) {
                System.out.print(b);
                out.write(b);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
