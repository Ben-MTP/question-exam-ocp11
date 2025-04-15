package com.core;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author manhkm
 * @created 15/4/2025
 * @project StandardTests_Test3
 * @description:
 */
public class Q12AtomicIntegerEx {
    static AtomicInteger ai = new AtomicInteger(0);

    public static void increment() {
//        ai.incrementAndGet();
        ai.addAndGet(1);
        ai.getAndAdd(1);
    }
}
