package com.core.trywithresource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class CopyDataAnotherResource {
    public static final String PATH_IN = "chapter-exception-assertions-localization/data/example.md";
    public static final String PATH_OUT = "chapter-exception-assertions-localization/data/out.txt";

    public static void main(String[] args) {
        Path pathIn = convertPathFromDirectory(PATH_IN);
        Path pathOut = convertPathFromDirectory(PATH_OUT);
        try {
            copyData1(pathIn, pathOut);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private static void copyData1(Path pathIn, Path pathOut) throws IOException {
        BufferedReader in = null;
        BufferedWriter out = null;

        try {
            in = Files.newBufferedReader(pathIn);
            out = Files.newBufferedWriter(pathOut);

            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
//                out.write(line);
                out.write(line);
                out.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (out != null) {
                out.close();
            }
            if (in != null) {
                in.close();
            }
        }
    }

    public static Path convertPathFromDirectory(String path) {
        return Paths.get(path);
    }
}
