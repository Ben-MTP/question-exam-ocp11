## **Modulepath và Classpath trong Java (Chương 6: Modular Applications – OCP Exam)**  

Trong Java, **modulepath** và **classpath** đều được dùng để tìm kiếm và tải các class khi chạy ứng dụng, nhưng chúng phục vụ các mục đích khác nhau và được sử dụng theo những cách khác nhau trong các bài toán thực tế.

---

## **1. Classpath – Dành cho ứng dụng không sử dụng module**  
### **📌 Khái niệm:**  
`classpath` là danh sách các thư mục và JAR chứa các class mà JVM sử dụng để tìm và nạp class.  

### **🛠 Cách sử dụng classpath**  
- Khi chạy chương trình, bạn có thể chỉ định `classpath` bằng tùy chọn `-classpath` hoặc `-cp`:
  ```sh
  java -cp libs/my-library.jar:libs/another-lib.jar com.example.Main
  ```
- Khi biên dịch:
  ```sh
  javac -cp libs/my-library.jar src/com/example/Main.java
  ```
- Nếu không chỉ định `classpath`, Java mặc định lấy từ biến môi trường `CLASSPATH`.

---

## **2. Modulepath – Dành cho ứng dụng sử dụng module**  
### **📌 Khái niệm:**  
`modulepath` là danh sách các module được JVM tìm kiếm khi chạy một ứng dụng modular.

### **🛠 Cách sử dụng modulepath**  
- Khi chạy chương trình:
  ```sh
  java --module-path mods --module com.example/com.example.Main
  ```
- Khi biên dịch:
  ```sh
  javac --module-path mods -d out --module-source-path src -m com.example
  ```
- Nếu module phụ thuộc vào một module khác, cần đặt module đó trong `modulepath`.

---

## **3. So sánh Classpath và Modulepath**
| **Tiêu chí** | **Classpath** | **Modulepath** |
|-------------|-------------|-------------|
| **Dành cho** | Ứng dụng kiểu cũ (Java 8 trở xuống) | Ứng dụng dùng module (Java 9 trở lên) |
| **Quản lý phụ thuộc** | Không rõ ràng (có thể gây xung đột class) | Rõ ràng (quy định dependencies trong `module-info.java`) |
| **Kiểm tra lỗi thời gian biên dịch** | Không phát hiện xung đột class sớm | Phát hiện lỗi module thiếu hoặc xung đột |
| **Chạy với `java`** | `java -cp ...` | `java --module-path ... --module ...` |
| **Sử dụng với JAR** | Dùng JAR thông thường | Dùng JAR có metadata module |

---

## **4. Khi nào dùng Classpath và Modulepath?**
### ✅ **Trường hợp sử dụng `classpath`**  
- Dự án cũ không sử dụng **module**  
- Chạy các ứng dụng Java SE 8 trở xuống  
- Sử dụng các thư viện không có module-info.java  

📌 **Ví dụ:**  
Bạn có một ứng dụng sử dụng thư viện ngoài:
```sh
java -cp libs/gson-2.8.9.jar:libs/log4j.jar com.example.Main
```

---

### ✅ **Trường hợp sử dụng `modulepath`**  
- Dự án Java 9+ có sử dụng **module**  
- Muốn kiểm soát tốt hơn về dependencies  
- Ứng dụng cần **Service Loader** hoặc **encapsulation mạnh hơn**  

📌 **Ví dụ:**  
Chạy ứng dụng Java có module:
```sh
java --module-path mods --module myapp/com.example.Main
```

---

## **5. Bài toán thực tế và cách chọn modulepath/classpath**
### 📌 **Bài toán 1: Nâng cấp ứng dụng từ Java 8 lên Java 11**
#### **Giải pháp:**  
- **Bước 1:** Chạy ứng dụng trên classpath  
- **Bước 2:** Tìm module phù hợp (dùng `jdeps`)  
- **Bước 3:** Chuyển dần từng phần của ứng dụng sang modulepath

📌 **Lệnh kiểm tra dependency:**
```sh
jdeps --module-path mods -s myapp.jar
```

---

### 📌 **Bài toán 2: Ứng dụng Java 11 cần sử dụng một thư viện Java 8**
#### **Giải pháp:**  
- Nếu thư viện **không có module-info.java**, chạy với classpath  
- Nếu thư viện có module, dùng modulepath

📌 **Chạy hỗn hợp (một số trên classpath, một số trên modulepath):**
```sh
java --module-path mods -cp legacy-lib.jar --module myapp/com.example.Main
```

---

## **6. Tổng kết**
| **Trường hợp** | **Dùng Classpath (`-cp`)** | **Dùng Modulepath (`--module-path`)** |
|-------------|-----------------|-----------------|
| Ứng dụng Java 8 trở xuống | ✅ | ❌ |
| Ứng dụng Java 9 trở lên, có module-info.java | ❌ | ✅ |
| Dùng thư viện không có module-info.java | ✅ | ❌ |
| Kiểm soát dependency tốt hơn | ❌ | ✅ |
| Tránh lỗi xung đột class | ❌ | ✅ |

💡 **Khi nâng cấp lên Java 11+, nên ưu tiên dùng modulepath để tận dụng tính năng module hóa.** 🚀