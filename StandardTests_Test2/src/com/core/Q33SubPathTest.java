package com.core;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Q33SubPathTest {
    static Path p1 = Paths.get("qq:\\finance\\data\\reports\\daily\\pnl.txt");

    public static void main(String[] args) {
        System.out.println(p1.subpath(0, 2));
    }
}
