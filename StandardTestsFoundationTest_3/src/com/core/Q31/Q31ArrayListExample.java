package com.core.Q31;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q31ArrayListExample {
    public static void main(String[] args) {
        // Khởi tạo cố định + thêm phần tử:
        List<Integer> arrayList = new ArrayList<>(5);

        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);

        // Thêm tiếp phần từ:
        arrayList.add(6);
        arrayList.add(7);
        arrayList.add(7);
        arrayList.add(7);
        arrayList.add(7);
        arrayList.add(7);
        arrayList.add(7);
        arrayList.add(7);
        arrayList.add(7);

        // Show data:
        System.out.println(arrayList);
        System.out.println("Current capacityOfArrayList: " + getCapacity(arrayList));
    }

    private static int getCapacity(List<Integer> list) {
        Field dataField = null;
        try {
            dataField = ArrayList.class.getDeclaredField("elementData");
            dataField.setAccessible(true);
            return ((Object[]) dataField.get(list)).length;
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
