package com.core.streams;

import java.io.*;

/**
 * @author manhkm
 * @created 9/10/2024
 * @project question-exam
 * @description:
 */
public class HighLevelStreamEx {
    public static void main(String[] args) {
        String pathFile = "2-chapter-8-nio/data/data.txt";
        try (var ois = new ObjectInputStream(
                new BufferedInputStream(
                        new FileInputStream(pathFile)))) {
            System.out.print(ois.readObject());
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * java.io.StreamCorruptedException: invalid stream header: 610D0A62
     * 	at java.base/java.io.ObjectInputStream.readStreamHeader(ObjectInputStream.java:947)
     * 	at java.base/java.io.ObjectInputStream.<init>(ObjectInputStream.java:386)
     * 	at com.core.streams.HighLevelStreamEx.main(HighLevelStreamEx.java:14)
     */
}
