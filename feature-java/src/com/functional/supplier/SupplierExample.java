package com.functional.supplier;

import java.util.function.Supplier;

/**
 * @author manhkm
 * @created 18/12/2024
 * @project java-feature
 * @description:
 * 1. Supplier<T>
 * Chức năng: Cung cấp một giá trị (không cần đầu vào, chỉ trả về một giá trị).
 * Phương thức:
 * T get();
 * Khi nào dùng: Khi bạn cần một giá trị nhưng không có tham số đầu vào.
 */
public class SupplierExample {
    public static void main(String[] args) {

        Supplier<String> supplier = () -> "Execute, Supplier";

        System.out.println(supplier.get());
    }
}
