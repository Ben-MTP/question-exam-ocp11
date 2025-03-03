# 🔍 **Chi Tiết về Stream Pipeline trong Java**

## 🌟 **1. Stream Pipeline là gì?**
**Stream Pipeline** là một chuỗi các hoạt động trên một `Stream` trong Java, giúp xử lý dữ liệu một cách tuần tự hoặc song song. Stream Pipeline **không thay đổi dữ liệu gốc** mà **tạo ra một luồng dữ liệu mới**, giúp lập trình **hiệu quả hơn, dễ đọc hơn, và tối ưu hiệu suất**.

---

## 🏗 **2. Các Thành Phần Cần Có trong Stream Pipeline**
Một Stream Pipeline trong Java **bắt buộc** phải có **3 thành phần**:
1. **Nguồn dữ liệu (Source)**: Là nơi cung cấp dữ liệu cho Stream (Collection, Array, I/O Stream, v.v.).
2. **Các thao tác trung gian (Intermediate Operations)**: Biến đổi, lọc hoặc sắp xếp dữ liệu (lazy).
3. **Thao tác kết thúc (Terminal Operation)**: Kết thúc stream và trả về kết quả (eager).

### 📌 **Cấu trúc của một Stream Pipeline**
```java
Stream<T> stream = source.stream()  // 1️⃣ Nguồn dữ liệu
                      .filter(...)   // 2️⃣ Operation trung gian
                      .map(...)      // 2️⃣ Operation trung gian
                      .sorted(...)   // 2️⃣ Operation trung gian
                      .collect(...); // 3️⃣ Operation kết thúc
```

---

## 🔄 **3. Cách Hoạt Động của Stream Pipeline**
Khi một Stream Pipeline chạy, nó **không thực hiện từng bước riêng lẻ**, mà thực hiện theo **lazy evaluation** (đánh giá lười biếng). Điều này có nghĩa là:
- **Các Intermediate Operations không chạy ngay** khi được gọi.
- **Chỉ khi gặp Terminal Operation**, Java mới bắt đầu xử lý toàn bộ Stream theo cách **tối ưu hóa**.

---

## 🚀 **4. Ví dụ Thực Tế về Stream Pipeline**
### 📝 **Ví dụ 1: Lọc danh sách số chẵn, bình phương chúng và tính tổng**
```java
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamPipelineExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        int sum = numbers.stream()   // 1️⃣ Nguồn dữ liệu (Stream từ List)
                         .filter(n -> n % 2 == 0) // 2️⃣ Lọc số chẵn
                         .map(n -> n * n) // 2️⃣ Bình phương số chẵn
                         .reduce(0, Integer::sum); // 3️⃣ Tính tổng

        System.out.println("Tổng bình phương số chẵn: " + sum);
    }
}
```
### 🔍 **Luồng xử lý**
1. **Nguồn dữ liệu**: `numbers.stream()`
2. **Intermediate Operations**:
    - `.filter(n -> n % 2 == 0)`: Giữ lại số chẵn.
    - `.map(n -> n * n)`: Bình phương số chẵn.
3. **Terminal Operation**:
    - `.reduce(0, Integer::sum)`: Cộng tất cả các phần tử lại.

✔ **Kết quả**: `2² + 4² + 6² + 8² + 10² = 220`

---

## 🎭 **5. Các Thành Phần Chính trong Stream Pipeline**
### 🔹 **(1) Nguồn dữ liệu (Source)**
Có thể lấy Stream từ nhiều nguồn khác nhau:
- **Collection**: `list.stream()`
- **Array**: `Arrays.stream(arr)`
- **IntStream, LongStream, DoubleStream**: `IntStream.range(1, 10)`
- **File I/O**: `Files.lines(Path.of("data.txt"))`
- **Random Stream**: `Stream.generate(Math::random)`

📌 **Ví dụ:**
```java
Stream<String> streamFromList = List.of("A", "B", "C").stream();
Stream<Integer> streamFromArray = Arrays.stream(new Integer[]{1, 2, 3});
IntStream rangeStream = IntStream.range(1, 5); // 1, 2, 3, 4
```

---

### 🔹 **(2) Intermediate Operations (Hoạt động trung gian)**
**Các thao tác này **LƯỜI BIẾNG** (Lazy), chỉ thực thi khi có Terminal Operation.**  
Một số toán tử phổ biến:
| Operation | Chức năng |
|-----------|-----------|
| `.filter(Predicate<T>)` | Lọc các phần tử thỏa mãn điều kiện |
| `.map(Function<T, R>)` | Biến đổi từng phần tử |
| `.sorted()` | Sắp xếp các phần tử |
| `.distinct()` | Loại bỏ phần tử trùng lặp |
| `.limit(n)` | Giới hạn số phần tử |
| `.skip(n)` | Bỏ qua n phần tử đầu tiên |

📌 **Ví dụ:**
```java
List<String> names = List.of("John", "Jane", "Jack", "Jill");

List<String> filteredNames = names.stream()
                                  .filter(name -> name.startsWith("J")) // Giữ lại tên bắt đầu bằng 'J'
                                  .map(String::toUpperCase) // Chuyển thành chữ hoa
                                  .sorted()
                                  .collect(Collectors.toList());

System.out.println(filteredNames); // [JACK, JANE, JILL, JOHN]
```

---

### 🔹 **(3) Terminal Operations (Hoạt động kết thúc)**
Là **bắt buộc**, kết thúc Stream và trả về kết quả.
| Operation | Chức năng |
|-----------|-----------|
| `.collect(Collectors.toList())` | Thu thập kết quả về List, Set, Map |
| `.forEach(Consumer<T>)` | Duyệt từng phần tử |
| `.reduce(identity, BinaryOperator<T>)` | Gộp các phần tử lại |
| `.count()` | Đếm số phần tử |
| `.anyMatch(Predicate<T>)` | Có phần tử nào thỏa mãn không? |
| `.allMatch(Predicate<T>)` | Tất cả phần tử có thỏa mãn không? |

📌 **Ví dụ:**
```java
long count = List.of(1, 2, 3, 4, 5, 6).stream()
                                       .filter(n -> n % 2 == 0)
                                       .count();
System.out.println("Số số chẵn: " + count);
```
✔ **Kết quả:** `3` (2, 4, 6)

---

## 🚀 **6. Stream Pipeline Tối Ưu Hóa Như Thế Nào?**
### ✅ **Lazy Evaluation (Đánh giá lười biếng)**
Stream **không thực thi từng bước một**, mà **gom tất cả operation thành một pipeline tối ưu**.

📌 **Ví dụ:**
```java
List<Integer> numbers = List.of(1, 2, 3, 4, 5);
numbers.stream()
       .filter(n -> {
           System.out.println("Filtering " + n);
           return n % 2 == 0;
       })
       .map(n -> {
           System.out.println("Mapping " + n);
           return n * n;
       })
       .forEach(System.out::println);
```
✔ **Cách hoạt động:** Java thực hiện từng phần tử một, thay vì lọc hết rồi mới map.

---

## 🎯 **7. Kết Luận**
- **Stream Pipeline** gồm **Nguồn dữ liệu**, **Intermediate Operations**, **Terminal Operation**.
- **Intermediate Operations là lazy**, chỉ chạy khi có Terminal Operation.
- **Tối ưu hiệu suất**, giúp code ngắn gọn, dễ đọc, ít lỗi hơn.
- **Hỗ trợ xử lý tuần tự hoặc song song** với `.parallelStream()`.

🚀 **Dùng Stream giúp code sạch, dễ bảo trì và nhanh hơn!**