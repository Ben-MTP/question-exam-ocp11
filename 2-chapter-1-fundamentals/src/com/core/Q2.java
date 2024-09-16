package com.core;

/**
 * @author manhkm
 * @created 9/16/2024
 * @project question-exam
 * @description:
 */
public class Q2 {
    enum Flavors {
        VANILLA, CHOCOLATE, STRAWBERRY;
        static final Flavors DEFAULT = STRAWBERRY;
        }

    public static void main(String[] args) {
        for(final var e : Flavors.values()){
            System.out.print(e.ordinal() + " ");
        }
    }
}
