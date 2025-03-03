package com.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class Q42HashtableExample {
    public static void main(String[] args) {

        Long startTime = System.currentTimeMillis();

        Hashtable<String, String> keyValueStore = new Hashtable<>();

        keyValueStore.put("username", "admin");
        keyValueStore.put("password", "bWFuaGttQDEyMw");
        keyValueStore.put("database", "myDB");

        Runnable task = () -> {
            String username = keyValueStore.get("username");
            System.out.println(Thread.currentThread().getName() + "-Username:" + username);
        };

        int numOfThread = 1_000;
        List<Thread> threadList = new ArrayList<>();
        for (int i = 0; i < numOfThread; i++) {
            Thread thread = new Thread(task);
            thread.setName("Thread-" + i);

            threadList.add(thread);
            thread.start();

            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Join all thread in application:
        try {
            for (Thread thread : threadList) {
                thread.join();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Finally stop main thread..." + (System.currentTimeMillis() - startTime) + " millis");
    }
}
