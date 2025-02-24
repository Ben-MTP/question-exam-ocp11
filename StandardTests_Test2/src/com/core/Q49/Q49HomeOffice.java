package com.core.Q49;

/**
 * @author manhkm
 * @created 24/2/2025
 * @project question-exam
 * @description:
 */
public class Q49HomeOffice implements Q49House, Q49Office {
    @Override
    public void lockTheGates() {
        Q49House.super.lockTheGates();
    }
}
