package com.core;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 24/2/2025
 * @project question-exam
 * @description:
 */
public class Q45ResolveOfPathExample {
    public static void main(String[] args) {
        writeData();
    }

    private static void writeData() {
        var p1 = Paths.get("\\temp\\records");
        var p2 = p1.resolve("clients.dat");
        System.out.println(p2 + " " + isValid(p2));
    }

    private static Object isValid(Path p) {
        return p.startsWith("temp") && p.endsWith("clients.dat");
    }
}
