package com.core;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;

/**
 * @author manhkm
 * @created 6/2/2025
 * @project question-exam
 * @description:
 *
 * i18N là một cách hỗ trợ trong Java, chứ không phải là một build-in trong Java.
 * Nó được sử dụng bằng sự kết hợp của:
 * + Local -> Xác định ngôn ngữ và vùng miền cụ thể
 * + ResourceBundle -> Đẩy lấy dữ liệu theo nguồn khác nhau được định nghĩa XXXX.properties theo dạng key-value
 * + NumberFormat -> chỉ định format số theo vùng miền
 * + DateFormat -> chỉ định ngày theo vùng miền cụ thể
 */
public class Q34I18N {
    public static void main(String[] args) {

        Locale locale = new Locale("vi", "VN");
        NumberFormat nf = NumberFormat.getCurrencyInstance(locale);
        System.out.println(nf.format(123456.78));

        // Sử dụng default locale để định dạng ngày:
        DateFormat df = DateFormat.getDateInstance();
        System.out.println("Date (Default Locale): " + df.format(new Date()));

        // Sử dụng Locale cụ thể để định dạng ngày:
        DateFormat dfVI = DateFormat.getDateInstance(DateFormat.LONG, locale);
        System.out.println("Date (VietNam Locale): " + dfVI.format(new Date()));
    }
}
