package com.core.Q24;

/**
 * @author manhkm
 * @created 6/2/2025
 * @project question-exam
 * @description:
 */
public class Q24PrivateConstructor {
    private static Q24PrivateConstructor instance;

    private Q24PrivateConstructor() {
        System.out.println("Singleton Instance Created...");
    }

    public static Q24PrivateConstructor getInstance() {
        if (instance == null) {
            instance = new Q24PrivateConstructor();
        }
        return instance;
    }

    void sayHello(){
        System.out.println("HelloWorld from Java Q24PrivateConstructor...");
    }
}
