## **Những ví dụ thực tế khi sử dụng `BitSet` trong Java**

`BitSet` là một cấu trúc dữ liệu tối ưu trong Java, thường được sử dụng khi làm việc với dữ liệu dạng **true/false**, đặc biệt khi xử lý **dữ liệu lớn**. Dưới đây là một số tình huống thực tế mà `BitSet` có thể phát huy tối đa hiệu quả.

---

## **1️⃣ Ứng dụng trong lọc số nguyên tố (Sàng Eratosthenes)**
### **Tại sao dùng `BitSet`?**
- Khi tìm số nguyên tố trong một phạm vi lớn (ví dụ 1 triệu số), nếu dùng `boolean[]` thì sẽ tốn ~1MB bộ nhớ, trong khi `BitSet` chỉ cần ~125KB.
- `BitSet` giúp tiết kiệm bộ nhớ và tối ưu tốc độ truy cập so với `boolean[]`.

### **Ví dụ minh họa**
```java
import java.util.BitSet;

public class SieveOfEratosthenes {
    public static void main(String[] args) {
        int n = 100; // Tìm số nguyên tố từ 1 đến 100
        BitSet prime = new BitSet(n + 1);
        prime.set(2, n + 1); // Đánh dấu tất cả số từ 2 đến n là số nguyên tố (true)

        for (int p = 2; p * p <= n; p++) {
            if (prime.get(p)) { // Nếu p là số nguyên tố
                for (int i = p * p; i <= n; i += p) {
                    prime.clear(i); // Đánh dấu i không phải số nguyên tố
                }
            }
        }

        // In ra các số nguyên tố
        System.out.print("Số nguyên tố từ 1 đến " + n + ": ");
        for (int i = 2; i <= n; i++) {
            if (prime.get(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
```
### **Output**
```
Số nguyên tố từ 1 đến 100: 2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 53 59 61 67 71 73 79 83 89 97
```
📌 **Lợi ích của `BitSet`**:
- **Tiết kiệm bộ nhớ** hơn so với `boolean[]`.
- **Duyệt và cập nhật trạng thái nhanh hơn** so với `ArrayList<Boolean>`.

---

## **2️⃣ Kiểm tra dãy số trùng lặp (Duplicate Finder)**
### **Tại sao dùng `BitSet`?**
- Khi cần kiểm tra xem số nào đã xuất hiện hay chưa trong một phạm vi lớn mà không cần lưu danh sách số đó.
- `BitSet` giúp đánh dấu nhanh chóng mà không cần duyệt toàn bộ danh sách.

### **Ví dụ minh họa**
```java
import java.util.BitSet;

public class DuplicateChecker {
    public static void main(String[] args) {
        int[] numbers = {3, 7, 5, 9, 3, 1, 5, 8};
        BitSet seen = new BitSet(10); // Giả sử số nằm trong khoảng từ 0-9

        for (int num : numbers) {
            if (seen.get(num)) {
                System.out.println("Số " + num + " bị trùng!");
            } else {
                seen.set(num); // Đánh dấu số này đã xuất hiện
            }
        }
    }
}
```
### **Output**
```
Số 3 bị trùng!
Số 5 bị trùng!
```
📌 **Lợi ích của `BitSet`**:
- **Tốc độ kiểm tra nhanh hơn** so với `HashSet<Integer>`.
- **Tiết kiệm bộ nhớ** hơn so với `boolean[]` hoặc `HashSet`.

---

## **3️⃣ Lưu trạng thái của 1 triệu user (User Activity Tracker)**
### **Tại sao dùng `BitSet`?**
- Giả sử có **1 triệu user**, cần lưu trạng thái **online/offline**.
- Dùng `BitSet` chỉ tốn **125 KB**, trong khi dùng `boolean[]` tốn **1MB** và `HashSet<Integer>` tốn **hơn 4MB**.

### **Ví dụ minh họa**
```java
import java.util.BitSet;

public class UserActivityTracker {
    public static void main(String[] args) {
        int totalUsers = 1_000_000;
        BitSet onlineUsers = new BitSet(totalUsers);

        // Đánh dấu một số user đang online
        onlineUsers.set(12345);
        onlineUsers.set(54321);
        onlineUsers.set(999999);

        // Kiểm tra user có online hay không
        System.out.println("User 12345 có online không? " + onlineUsers.get(12345)); // true
        System.out.println("User 999999 có online không? " + onlineUsers.get(999999)); // true
        System.out.println("User 555 có online không? " + onlineUsers.get(555)); // false
    }
}
```
### **Output**
```
User 12345 có online không? true
User 999999 có online không? true
User 555 có online không? false
```
📌 **Lợi ích của `BitSet`**:
- **Lưu trạng thái online/offline tối ưu bộ nhớ**.
- **Truy xuất nhanh** hơn `HashSet` hoặc `boolean[]`.

---

## **4️⃣ Xử lý tập hợp nhị phân (Bitwise Operations)**
### **Tại sao dùng `BitSet`?**
- Khi cần thực hiện các phép toán trên tập hợp (`AND`, `OR`, `XOR`) một cách hiệu quả.
- `BitSet` hỗ trợ **các phép toán trên bit** nhanh hơn nhiều so với `List<Boolean>`.

### **Ví dụ minh họa**
```java
import java.util.BitSet;

public class BitwiseOperations {
    public static void main(String[] args) {
        BitSet set1 = new BitSet();
        BitSet set2 = new BitSet();

        set1.set(1);
        set1.set(2);
        set1.set(4);

        set2.set(2);
        set2.set(4);
        set2.set(5);

        // Phép toán AND (Chỉ giữ lại các bit có ở cả hai tập hợp)
        set1.and(set2);
        System.out.println("AND: " + set1); // {2, 4}

        // Phép toán OR (Hợp của hai tập hợp)
        set1.set(1);
        set1.set(4);
        set1.or(set2);
        System.out.println("OR: " + set1); // {1, 2, 4, 5}

        // Phép toán XOR (Giữ các bit chỉ xuất hiện trong một tập hợp)
        set1.xor(set2);
        System.out.println("XOR: " + set1); // {1}
    }
}
```
### **Output**
```
AND: {2, 4}
OR: {1, 2, 4, 5}
XOR: {1}
```
📌 **Lợi ích của `BitSet`**:
- Hỗ trợ **các phép toán logic trên tập hợp bit** nhanh và tối ưu hơn `Set<Integer>`.

---

## **Tổng kết**
| **Ứng dụng thực tế** | **Lợi ích của `BitSet`** |
|----------------------|-------------------------|
| **Sàng số nguyên tố** | Tối ưu bộ nhớ so với `boolean[]` |
| **Kiểm tra số trùng** | Truy xuất nhanh hơn `HashSet<Integer>` |
| **Lưu trạng thái user** | Chỉ tốn 125KB cho 1 triệu user |
| **Thao tác trên tập hợp bit** | Hỗ trợ các phép toán `AND`, `OR`, `XOR` nhanh chóng |

🎯 **Khi nào nên dùng `BitSet`?**  
✅ Khi làm việc với **dữ liệu nhị phân (0/1)**.  
✅ Khi cần **tiết kiệm bộ nhớ** hơn `boolean[]`.  
✅ Khi cần thực hiện các phép toán bit nhanh.

🚀 Nếu bạn đang cần một cách **tối ưu hóa bộ nhớ và hiệu suất** khi làm việc với dữ liệu nhị phân, `BitSet` là lựa chọn tốt nhất!