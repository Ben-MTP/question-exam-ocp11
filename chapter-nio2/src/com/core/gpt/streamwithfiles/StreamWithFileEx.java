package com.core.gpt.streamwithfiles;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 */
public class StreamWithFileEx {
    public static void main(String[] args) {
        String pathFile = "chapter-nio2/data/data.txt";
        String pathDirectory = "chapter-nio2/data";
        Path path = Path.of(pathDirectory);

//        printDataOfFile(path);

        showFileOfDirectory(path, 1);
//        System.out.println("-------------------------");
//        showFileOfDirectory(path, 2);

        searchFileOfDirectory(path);

    }

    private static void searchFileOfDirectory(Path path) {
        try (Stream<Path> stream = Files.find(
                path,
                Integer.MAX_VALUE,
                (a, attr) -> {
                    return a.toString().endsWith(".txt");
                })) {
            stream.forEach(s -> {
                System.out.println(s);
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void showFileOfDirectory(Path path, int option) {
        if (option == 1) {
            // List file and directories (1 level)
            try (Stream<Path> files = Files.list(path)) {
                files.forEach(s -> {
                    System.out.println(s);
                });
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (option == 2) {
            // Walk file tree (all levels)
            try (Stream<Path> paths = Files.walk(path)) {
                paths.forEach(s -> {
                    System.out.println(s);
                });
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static void printDataOfFile(Path path) {
        try (Stream<String> lines = Files.lines(path)) {
            lines.forEach(s -> {
                System.out.println(s);
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
