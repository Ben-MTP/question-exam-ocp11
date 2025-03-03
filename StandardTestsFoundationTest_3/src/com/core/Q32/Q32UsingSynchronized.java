package com.core.Q32;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q32UsingSynchronized {

    // Using synchronized for method:
    public synchronized void methodAction() {
        System.out.println("Synchronized method....");
    }

    // Using synchronized for blockCode:
    public void methodActionBlockCode() {
        synchronized (this) {
            // TODO: Todo something...
        }
    }
}
