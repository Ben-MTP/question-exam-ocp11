package com.core.Q4;

/**
 * @author manhkm
 * @created 18/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public interface Q4Bungalow extends Q4House {
    default String getAddress() {
        return "101 Smart Str";
    }
}
