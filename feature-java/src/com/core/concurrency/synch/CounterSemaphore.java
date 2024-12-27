package com.core.concurrency.synch;

import java.util.concurrent.Semaphore;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class CounterSemaphore {

    private Semaphore ticket = new Semaphore(1);

    private int count = 0;

    void increment() {
        try {
            ticket.acquire();
            count++;
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            ticket.release();
        }
    }

    void decreasing() {
        try {
            ticket.acquire();
            count--;
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            ticket.release();
        }
    }

    int getCount() {
        return count;
    }

}
