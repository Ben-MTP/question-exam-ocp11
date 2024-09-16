package com.core;

/**
 * @author manhkm
 * @created 9/16/2024
 * @project question-exam
 * @description:
 */
public class Q7IceCream {
    enum Flavors {
        CHOCOLATE, STRAWBERRY, VANILLA
    }
    public static void main(String[] args) {
        Flavors STRAWBERRY = null;
        switch (STRAWBERRY) {
            // Flavors.CHOCOLATE
            case VANILLA: System.out.print("v");
            case CHOCOLATE: System.out.print("c");
            case STRAWBERRY: System.out.print("s");
                break;
            default: System.out.println("missing flavor"); }
    }
}
