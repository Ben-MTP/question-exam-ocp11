package com.core.Q38;

import java.util.Arrays;
import java.util.List;

/**
 * @author manhkm
 * @created 14/4/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q38ListOfEx {
    public static void main(String[] args) {
        String[] array = {"a", "b", "c", "d"};

        // Trả về một danh sách bất biến: Không thể thêm, xóa, hoặc sửa đổi phần tử.
        // Không cho phép phần tử null -> nếu có sẽ gây NullPointerException
        // Không liên kết với bất kỳ mảng gốc nào

        List<String> list = List.of(array);

//        list.set(0, "manhkm");
        array[1] = "y";

        printData(array);
        printData(list);
    }

    public static void printData(String[] arr) {
        System.out.println("Array: " + Arrays.toString(arr));
    }

    public static void printData(List<String> list) {
        System.out.println(" List: " + list);
    }
}
