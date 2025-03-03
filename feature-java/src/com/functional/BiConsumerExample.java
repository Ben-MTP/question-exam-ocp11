package com.functional;

import java.util.function.BiConsumer;

/**
 * @author manhkm
 * @created 5/2/2025
 * @project question-exam
 * @description:
 *
 * Khi cần thao tác trên hai đầu vào nhưng không cần trả về kết quả
 *
 * BiConsumer<T, U> = Nhận vào T, U, không trả về gì
 * BiConsumer = hai tham số đầu vào không trả về gì
 *
 * In hai tham số
 */
public class BiConsumerExample {
    public static void main(String[] args) {
        BiConsumer<String, Integer> printPerson = (name, age) -> {
            System.out.println(name + " is " + age + " years old.");
        };

        printPerson.accept("ManhKM", 18);
    }
}
