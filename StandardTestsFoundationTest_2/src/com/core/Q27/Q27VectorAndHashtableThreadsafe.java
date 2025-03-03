package com.core.Q27;

import java.util.Arrays;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Vector;

/**
 * @author manhkm
 * @created 6/2/2025
 * @project question-exam
 * @description:
 */
public class Q27VectorAndHashtableThreadsafe {

    public static void main(String[] args) {
        Vector<String> vector = new Vector<>();
        vector.add("Khong");
        vector.add("Minh");
        vector.add("Manh");
        System.out.println(vector);

        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(1, "Khong");
        hashtable.put(2, "Minh");
        hashtable.put(3, "Manh");
        System.out.println(hashtable);
    }
}
