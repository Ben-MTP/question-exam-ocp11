package com.core;

import java.io.IOException;

/**
 * @author manhkm
 * @created 3/2/2025
 * @project question-exam
 * @description:
 */
public class Q12Throws {
    void readFile() throws IOException {
        throw new IOException("File not found");
    }

    void causeError() throws OutOfMemoryError {
        throw new OutOfMemoryError("Memory is full");
    }

    void divideByZero() throws ArithmeticException {
        throw new ArithmeticException("Cannot divide by zero");
    }
}
