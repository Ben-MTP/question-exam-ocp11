package com.core.Q5;

/**
 * @author manhkm
 * @created 27/2/2025
 * @project question-exam
 * @description:
 */
public class MyResource implements AutoCloseable {

    @Override
    public void close() throws Exception {
        throw new RuntimeException("Exception in close()");
    }
}
