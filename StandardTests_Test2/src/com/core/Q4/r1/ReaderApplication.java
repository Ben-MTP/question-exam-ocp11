package com.core.Q4.r1;

import com.core.Q4.w1.Student;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class ReaderApplication {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("StandardTests_Test2/data/student.ser");
             ObjectInputStream is = new ObjectInputStream(fis)) {

//            Student s = (Student) is.readObject();
            Student s = (Student) is.readObject();
            is.close();
            System.out.println("Loaded " + s);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
