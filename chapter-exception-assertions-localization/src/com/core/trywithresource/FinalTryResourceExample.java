package com.core.trywithresource;

import java.io.IOException;

/**
 * @author manhkm
 * @created 30/12/2024
 * @project question-exam
 * @description:
 */
public class FinalTryResourceExample {
    public static void main(String[] args) {
        relax();
    }

    public static void relax() {
        final var bookReader = new MyFileReader("4");
        MyFileReader movieReader = new MyFileReader("5");

        try (bookReader;
             var tvReader = new MyFileReader("6");
             movieReader) {
            System.out.println("Try Block");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Finally Block");
        }
    }
}
