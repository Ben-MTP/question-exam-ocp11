package com.core.concurrency.synch;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class MyThreadCounter extends Thread {
    private CounterSynchronized counterSynchronized;

    public MyThreadCounter(CounterSynchronized counterSynchronized) {
        this.counterSynchronized = counterSynchronized;
    }

    @Override
    public void run() {
        this.counterSynchronized.increment();
        showCurrentCounter(counterSynchronized);
    }

    private void showCurrentCounter(CounterSynchronized counterSynchronized) {
        System.out.println(Thread.currentThread().getName() + " - " + counterSynchronized.getCount());
    }
}
