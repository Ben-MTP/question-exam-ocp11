package com.core.q11;

/**
 * @author manhkm
 * @created 9/16/2024
 * @project question-exam
 * @description:
 */
public interface CanSprint extends CanWalk, CanRun{
    void print();

    default void walk(int speed){
        System.out.println("Sprinting");
    }

    private void testWalk(){}

    @Override
    default void walk() {
        CanWalk.super.walk();
    }
}
