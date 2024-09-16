package com.core.q11;

/**
 * @author manhkm
 * @created 9/16/2024
 * @project question-exam
 * @description:
 */
public interface CanRun {
    abstract public void run();

    private void testWalk() {
    }

    default void walk() {
        System.out.println("Running");
    }
}
