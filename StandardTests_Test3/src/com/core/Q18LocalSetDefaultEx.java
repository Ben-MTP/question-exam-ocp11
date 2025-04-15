package com.core;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * @author manhkm
 * @created 15/4/2025
 * @project StandardTests_Test3
 * @description:
 */
public class Q18LocalSetDefaultEx {
    public static void main(String[] args) {
        // Giả sử người dùng sử dụng chọn quốc gia:
        Locale vietnam = new Locale("vi", "VN");
        Locale.setDefault(Locale.Category.FORMAT, vietnam);

        double amount = 1234.56;
        double percentage = 0.45678;

        // Định dạng tiền tệ:
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance();
        String currency = currencyFormat.format(amount);

        // Định dạng phần trăm:
        NumberFormat percentFormat = NumberFormat.getPercentInstance();
        percentFormat.setMaximumFractionDigits(1);
        String percent = percentFormat.format(percentage);

        System.out.println("Tiền: " + currency);
        System.out.println("Phần trăm: " + percent);

        // Tiền: $1,234.56
        // Phần trăm: 45.7%
    }
}
