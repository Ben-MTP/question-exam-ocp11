package com.core.concurrency.synch;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class CounterSynchronized {
    private int count = 0;

    synchronized void increment() {
        count++;
    }

    void decreasing() {
        count--;
    }

    int getCount() {
        return count;
    }
}
