package com.core.trywithresource;

import java.io.*;

/**
 * @author manhkm
 * @created 30/12/2024
 * @project question-exam
 * @description:
 *
 * Bất kỳ lớp cài đặt (implement) Interface Closeable có thể được sử dụng với cấu trúc try-with-resource.
 *
 */
public class TryMultiResourceExample {

    private static final String PATH_FILE = "chapter-exception-assertions-localization/data/example.md";

    public static void main(String[] args) throws FileNotFoundException, IOException {

        try (Reader reader = new FileReader(PATH_FILE);
             BufferedReader br = new BufferedReader(reader)) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
