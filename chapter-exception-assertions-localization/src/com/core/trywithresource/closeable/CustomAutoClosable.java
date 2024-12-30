package com.core.trywithresource.closeable;

/**
 * @author manhkm
 * @created 30/12/2024
 * @project question-exam
 * @description: Custom lại việc Auto Closeable để giải phóng tài nguyên trong khi sử dụng try-with-resource
 */
public class CustomAutoClosable implements AutoCloseable {

    public void yourAction() {
        System.out.println("Doing something...");
    }

    @Override
    public void close() throws Exception {
        System.out.println("Execute method closing...");
    }
}
