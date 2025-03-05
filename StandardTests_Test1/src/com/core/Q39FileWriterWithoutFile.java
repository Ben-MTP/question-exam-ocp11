package com.core;

import java.io.FileWriter;
import java.io.IOException;

/**
 * @author manhkm
 * @created 5/3/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q39FileWriterWithoutFile {
    public static void main(String[] args) throws IOException {
        var fw = new FileWriter("text.txt");
        fw.write("hello@123");
        fw.close();
    }
}
