package com.core.topic.serialization;

import java.io.*;

/**
 * @author manhkm
 * @created 14/1/2025
 * @project question-exam
 * @description:
 */
public class SerializationExample {
    public static void main(String[] args) {
        String filePath = "2-chapter-8-nio/data/person.ser";

        // TH1: Ghi xuống file:
        // B1: New instance: FileOutputStream + ObjectOutputStream:
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            // B2: New instance Person:
            Person person = new Person("Khong Minh Manh", 18);
            oos.writeObject(person);

            System.out.println("Object serialized: " + person);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // TH2: Đọc từ file:
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Person person = (Person) ois.readObject();
            System.out.println("Object deserialized: " + person);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
