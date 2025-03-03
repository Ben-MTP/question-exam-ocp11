package com.core.Q01;

import java.io.IOException;

/**
 * @author manhkm
 * @created 13/2/2025
 * @project question-exam
 * @description:
 * Parent --> IOException
 * Child -> RuntimeException... -> OK -> vì nó ngang cấp
 */
public class Q01Child extends Q01Parent {
    @Override
    void show() throws RuntimeException {
        // Coding something...
    }
}
