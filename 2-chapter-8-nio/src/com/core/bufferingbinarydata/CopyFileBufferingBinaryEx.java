package com.core.bufferingbinarydata;

import java.io.*;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 */
public class CopyFileBufferingBinaryEx {
    public static void main(String[] args) {
        File source = new File("2-chapter-8-nio/data/data.txt");
        File destin = new File("2-chapter-8-nio/data/dest-buffering.txt");

        copyFile(source, destin);
    }

    private static void copyFile(File src, File dest) {
        try (var in = new BufferedInputStream(new FileInputStream(src)); var out = new BufferedOutputStream(new FileOutputStream(dest))) {

            var buffer = new byte[1024];
            int lengthRead;
            while ((lengthRead = in.read(buffer)) > 0) {
                out.write(buffer, 0, lengthRead);
                out.flush();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
