package com.core;

/**
 * @author manhkm
 * @created 27/2/2025
 * @project question-exam
 * @description: Format của một vòng For Loop:
 * for({init-data}; {condition - true/false}; {incr, dcr - tăng giảm giá trị})
 */
public class Q44ForLoopCustom {

    public static void main(String[] args) {

        // A1: Không có điều kiện rõ ràng, trong {condition - trả về true/false}
//        for (var i = 5; i == 0; i--) {
//
//        }

        // A2: Khai báo biến ra ngoài:
        // {init} - chỉ để khai báo, không có kiểu khai báo trước rồi gán ở đây.
//        var j = 5;
//        for(int i=0, j+=5;  i<j ; i++) {  j--;  }

        // A3: Thiếu khởi tạo giá trị cho i:
//        int i, j;
//        for (j = 10; i < j; j--) {
//            i += 2;
//        }

        // A4: Không khai báo giá trị trong vòng for:
//        var i = 10;
//        for (; i > 10; i--) {
//
//        }

        // A5: Khai báo giá trị kiểu rõ ràng: int, kết hợp nhiều điều kiện tăng giảm.
        for (int i = 0, j = 10; i < j; i++, --j) {
            ;
        }


        // A6: Điều kiện tăng giảm gồm nhiều giá trị
        // 'var' is not allowed in a compound declaration
//        for(var i =0, j = 10; i < j; i++, --j) {
//
//        }
    }
}
