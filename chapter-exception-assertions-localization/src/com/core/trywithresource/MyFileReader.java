package com.core.trywithresource;

import java.io.Closeable;
import java.io.IOException;

/**
 * @author manhkm
 * @created 30/12/2024
 * @project question-exam
 * @description:
 */
public class MyFileReader implements Closeable {
    private String value;

    public MyFileReader(String s) {
        System.out.println("Execute init MyFileReader...");
        this.value = s;
    }

    @Override
    public void close() throws IOException {
        System.out.println("Closed: " + this.value);
    }
}
