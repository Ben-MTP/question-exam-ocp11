package com.core.Q36.transientdemo;

import java.io.*;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class TransientExample {
    public static void main(String[] args) {
        // Init data:
        User usr = new User("Khong Minh Manh", "mypassword@123");

        // Định nghĩa đường dẫn file:
        final String PATH_FILE = "StandardTestsFoundationTest_3/data/user.ser";

        // Ghi đối tượng vào file:
        writeDataIntoFile(usr, PATH_FILE);

        // Đọc đối tượng từ file:
        printDataFromFile(PATH_FILE);
    }

    private static void printDataFromFile(String pathFile) {
        System.out.println("Execute method printDataFromFile...");
        try (FileInputStream fis = new FileInputStream(pathFile);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            User user = (User) ois.readObject();

            // Print Data:
            System.out.println("username: " + user.getUsername());

            // null tại vì password được đánh dấu là transient, nên khi đọc lại file, giá trị của nó không được phục hồi
            System.out.println("password: " + user.getPassword());
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static void writeDataIntoFile(User usr, String pathFile) {
        System.out.println("Execute method writeDataInfoFile...");
        try (FileOutputStream fos = new FileOutputStream(pathFile);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(usr);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
