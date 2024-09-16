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
            case Flavors.VANILLA: System.out.print("v");
            case Flavors.CHOCOLATE: System.out.print("c");
            case Flavors.STRAWBERRY: System.out.print("s");
                break;
            default: System.out.println("missing flavor"); }
    }
}
