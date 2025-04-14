package com.core.Q25;

/**
 * @author manhkm
 * @created 19/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q25B extends Q25A {
    int i = 4;

    public static void main(String[] args) {
        Q25A a = new Q25B();
        a.print();
    }

//    @Override
    void printB() {
        System.out.println(i + " ");
    }

    void print() {
        System.out.println(i + " ");
    }
}
