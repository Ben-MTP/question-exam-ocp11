package com.core;

/**
 * @author manhkm
 * @created 4/3/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q31AssignOfCondition {
    public static void main(String[] args) {
        boolean b1 = false;
        int i1 = 2;
        int i2 = 3;
        /**
         * Toán tự == có độ ưu tiên cao hơn = -> nên nó được thực thi trước
         * Lúc này ~ b1 = false -> trả về false -> xxxx
         *
         * Nếu thay i1 = 10 -> trả về int 10 --> không đúng về mặt cú pháp -> vì if chỉ nhận kiểu boolean.
         */
        if (b1 = i1 == i2) {        // Trong đó là phép gán boolean
            System.out.println("true");
        } else {
            System.out.println("false");
        }

        int a1 = 10;
        int a2 = 20;
        System.out.println(a2 + (a1 = 20));

        int a3 = 20;
        int a4 = 20;
        if ((a4 = a3 + 1) != a3) {
            System.out.println("current a4: " + a4 + " - current a3: " + a3);
        }
    }
}
