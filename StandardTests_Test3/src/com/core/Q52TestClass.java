package com.core;

import com.core.Q39.TestClass;

/**
 * @author manhkm
 * @created 22/4/2025
 * @project StandardTests_Test3
 * @description:
 */
public class Q52TestClass {
    int x = 5;

    int getX() {
        return x;
    }

    public static void main(String[] args) {
        Q52TestClass tc = new Q52TestClass();
        tc.looper();
        System.out.println(tc.x);
    }

    public void looper() {
        var x = 0;
        while ((x = getX()) != 0) {
            for (int m = 10; m >= 0; m--) {
                x = m;
                System.out.println(x + " - " + m);
            }
        }
    }
}
