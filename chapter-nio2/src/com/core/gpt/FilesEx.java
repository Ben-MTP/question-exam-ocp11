package com.core.gpt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.MessageFormat;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 */
public class FilesEx {
    public static void main(String[] args) {
//        Path filePath = Paths.get("chapter-nio2/data/data.txt");
        Path source = Paths.get("chapter-nio2/data/source.txt");
        Path sourceNew = Paths.get("chapter-nio2/data/source2.txt");
        Path sourceDir = Paths.get("chapter-nio2/data/temp/temp1/temp1.1");
        Path destination = Paths.get("chapter-nio2/data/destination.txt");

//         checkExistsFile(source);

//        copyFile(source, destination);

//        moveFile(source, destination);

//        checkExistsFile(destination);

//         deleteFile(destination);

//        createFile(sourceNew);

        createDirectory(sourceDir);
    }

    private static void createDirectory(Path newDir) {
        try {
            Files.createDirectory(newDir);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void createFile(Path newFile) {
        try {
            if (!checkExistsFile(newFile)) {
                Files.createFile(newFile);
                System.out.println("Create file success...");
            } else {
                System.out.println("Create file fail...");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void deleteFile(Path path) {
        try {
            Files.delete(path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void moveFile(Path source, Path destination) {
        try {
            Files.move(source, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void copyFile(Path source, Path destination) {
        try {
            Files.copy(source, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static boolean checkExistsFile(Path filePath) {
        if (Files.exists(filePath)) {
            System.out.println(MessageFormat.format("File {0} exist in System...", filePath.getFileName()));
            return true;
        }
        System.out.println(MessageFormat.format("File {0} does not exist....", filePath.getFileName()));
        return false;
    }
}
