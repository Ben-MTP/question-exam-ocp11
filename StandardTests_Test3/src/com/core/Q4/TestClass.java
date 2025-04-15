package com.core.Q4;

/**
 * @author manhkm
 * @created 15/4/2025
 * @project StandardTests_Test3
 * @description:
 */
public class TestClass {
    public static void main(String[] args) {
        var w1 = new Writer();
        var w2 = new Writer();
        var d1 = new Data(1);
        var d2 = new Data(2);
        new Thread(()->{w1.write(d1, d2);}).start();
//        new Thread(()->{w2.write(d1, d2);}).start();
        new Thread(()->{w2.write(d2, d1);}).start();
    }
}
