package com.core;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author manhkm
 * @created 27/2/2025
 * @project question-exam
 * @description:
 */
public class Q41ArrayDeque {
    public static void main(String[] args) {
        // Init data of Queue:
        Deque<Integer> d = new ArrayDeque<>();
        d.push(1);
        d.push(2);
        d.push(3);

        System.out.println(d.pollFirst());
        System.out.println(d.poll());
        System.out.println(d.pollLast());

    }
}
