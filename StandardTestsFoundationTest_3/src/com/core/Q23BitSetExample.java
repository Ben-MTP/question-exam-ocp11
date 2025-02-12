package com.core;

import java.util.BitSet;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description: Demo cách sử dụng của BitSet trong Java.
 * Nhận vào giá trị của Index --> khi đó vị trí đó có giá trị là true
 * Nếu index đó không có giá trị --> nó là false
 * <p>
 * Kiểm tra dãy số trùng lặp (Duplicate Finder)
 */
public class Q23BitSetExample {
    public static void main(String[] args) {

        // Tập dữ liệu cần check:
        int[] numbers = {3, 7, 5, 9, 3, 1, 5, 8, 9, 3, 1, 5, 8, 9, 3, 1, 5, 8, 9, 3, 1, 5, 8, 9, 3, 1, 5, 8, 9, 3, 1, 5, 8};

        // Giả sử số nằm trong khoảng từ 0-9:
        BitSet seen = new BitSet(10);

        for (int num : numbers) {
            if (seen.get(num)) {
                System.out.println("Số " + num + " bị trùng!");
            } else {
                seen.set(num);
            }
        }
    }
}
