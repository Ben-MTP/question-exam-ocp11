package com.core.Q5;

/**
 * @author manhkm
 * @created 27/2/2025
 * @project StandardTests_Test1
 * @description:
 */
public class SuppressedExceptionDemo {
    public static void main(String[] args) throws Exception {
        try (MyResource res = new MyResource()) {
            // Execute method in line try-catch-resource:
            executeService();
        } catch (Exception e) {
            System.out.println("Main Exception: " + e);
            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("Suppressed Exception: " + suppressed);
            }
        }
    }

    private static void executeService() throws Exception {
        throw new Exception("Exception in try-block...");
    }
}
