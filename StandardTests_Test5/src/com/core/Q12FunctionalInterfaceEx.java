package com.core;

import java.util.Locale;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * @author manhkm
 * @created 8/5/2025
 * @project StandardTests_Test5
 * @description:
 * How to print "BOB"
 */
public class Q12FunctionalInterfaceEx {
    public static void main(String[] args) {

        String name = "bob";
        String val = null;
//        val = executeMethod1(name, val);
        val = executeMethod2(name, val);
        System.out.println(val);
    }

    private static String executeMethod2(String name, String val) {
        Function<Locale, String> f = name::toUpperCase;
//        val = f.apply(Locale.ENGLISH);
        val = f.apply();
        return val;
    }

    /**
     * Vì biến val không được lấy ra dùng mà bị ghi đè ngay lập tức
     * Nghĩa là nó có thể chuyển thành một biến cục bộ trong hàm đó.
     * @param name
     * @param val
     * @return
     */
    private static String executeMethod1(String name, String val) {
        Supplier<String> s = name::toUpperCase;
        val = s.get();
        return val;
    }
}
