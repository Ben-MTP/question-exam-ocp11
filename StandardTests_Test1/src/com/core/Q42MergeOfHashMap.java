package com.core;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @author manhkm
 * @created 27/2/2025
 * @project question-exam
 * @description:
 */
public class Q42MergeOfHashMap {
    public static void main(String[] args) {
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("a", 1);
        map1.put(null, null);

        /**
         * TODO: Giải thích hàm merge trong Map:
         * Merge: {key}, {new_value}, {động tác thực hiện BiFunction(old_value, new_value)}
         * Nếu key tồn tại + giá trị khác null -> giá trị mới bằng kết quả của BiFunction
         * Nếu key không tồn tại (hoặc null) -> nó apply luôn giá trị mới cho key đó.
         * Nếu key tồn tại + value null -> nó apply luôn giá trị mới cho key đó.
         */
        map1.merge("b", 1, (i1, i2) -> {
            return i1 + i2;
        });     //--> 2

        map1.merge("c", 3, (i1, i2) -> {
           return i1 + i2;
        });

        // Show data of map1:
        System.out.println(map1);

    }
}
