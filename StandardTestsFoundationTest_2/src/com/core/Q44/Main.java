package com.core.Q44;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 * Bài toán: Muốn lấy danh sách các @Schedule được áp dụng vào RepeatableExample.
 * Có thể dùng Reflection như sau
 */
public class Main {
    public static void main(String[] args) {
        Class<RepeatableExample> obj = RepeatableExample.class;

        // Lấy danh sách các Annotation @Schedule:
        Schedule[] schedules = obj.getAnnotationsByType(Schedule.class);

        System.out.println("Size of Annotation: " + schedules.length);

        for(Schedule schedule : schedules) {
            System.out.println("Day: " + schedule.day());
        }
    }
}
