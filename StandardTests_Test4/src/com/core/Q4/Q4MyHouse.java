package com.core.Q4;

/**
 * @author manhkm
 * @created 18/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q4MyHouse implements Q4Bungalow, Q4House {

    /**
     * Khi được cài đè Override method trong Class Implement thì nó sẽ lấy theo phương thức Override này.
     * Chứ không lấy theo method mặc định của Interface nữa.
     * @return
     */
    @Override
    public String getAddress() {
        return "101 MyHouse - Xuan Dinh, Bac Tu Liem, Ha Noi";
    }
}
