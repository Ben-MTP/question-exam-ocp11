package com.core.trywithresource.closeable;

/**
 * @author manhkm
 * @created 30/12/2024
 * @project question-exam
 * @description:
 *
 * out of print:
 * Doing something...
 * Execute method closing...
 *
 * Nghĩa là khi thực hiện hành động chính của nó xong.
 * Thì nó cũng sẽ tự động close resource -> giải phóng tài nguyên của chương trình.
 */
public class CustomAutoClosableExample {
    public static void main(String[] args) {
        try (CustomAutoClosable closable = new CustomAutoClosable()) {
            closable.yourAction();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
