package com.core.concurrency.synch;

import java.util.concurrent.locks.ReentrantLock;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class CounterReentranceLock {

    private final ReentrantLock lock = new ReentrantLock();

    private int count = 0;

    void increment() {
        try {
            lock.lock();
            count++;
        } finally {
            lock.unlock();
        }
    }

    void decreasing() {
        try {
            lock.lock();
            count--;
        } finally {
            lock.unlock();
        }
    }

    int getCount() {
        return count;
    }
}
