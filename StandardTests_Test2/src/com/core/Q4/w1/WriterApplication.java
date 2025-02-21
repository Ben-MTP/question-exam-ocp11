package com.core.Q4.w1;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class WriterApplication {
    public static void main(String[] args) {
        try(FileOutputStream fos = new FileOutputStream("StandardTests_Test2/data/student.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            Student s = new Student();
            s.name = "bob";
            s.grade = "10";

            oos.writeObject(s);
            System.out.println("Writer Object success...");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
