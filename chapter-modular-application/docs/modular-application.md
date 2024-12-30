### Chapter 17: **Modular Applications**
Chương này tập trung vào việc làm quen với các module trong Java 9 trở đi, bao gồm các khái niệm, cách triển khai, và cách làm việc với các ứng dụng modular. Dưới đây là phần chi tiết cho từng nội dung.

---

### **Migration to a Modular Application**

#### **1. Migrate an Application to Java SE 11**
Chuyển ứng dụng được phát triển bằng các phiên bản Java trước SE 9 sang Java SE 11 yêu cầu:
- **Top-Down Migration:** Chuyển đổi ứng dụng cấp cao trước (modules chính), sau đó đến các thư viện cấp thấp.
- **Bottom-Up Migration:** Bắt đầu từ các thư viện và thành phần cấp thấp để đảm bảo chúng sẵn sàng hoạt động với hệ thống module mới.

Ví dụ minh họa:  
Ứng dụng Java SE 8 sử dụng hai package `com.example.util` và `com.example.app`.
1. **Splitting the Application into Modules:**
    - Tạo hai module:
        - `com.example.util` → module xử lý logic tiện ích.
        - `com.example.app` → module chính sử dụng `com.example.util`.
2. **Module Descriptor (`module-info.java`):**  
   Tạo tệp `module-info.java` cho mỗi module:
   ```java
   // Module descriptor for com.example.util
   module com.example.util {
       exports com.example.util;
   }
   
   // Module descriptor for com.example.app
   module com.example.app {
       requires com.example.util;
   }
   ```

#### **2. Using jdeps to Analyze Dependencies**
`jdeps` là công cụ phân tích các phụ thuộc của code.
- **Mục tiêu:** Tìm hiểu dependencies của ứng dụng và xác định các dependency vòng lặp.

Ví dụ:  
Nếu file JAR là `app.jar`, chạy lệnh:
```bash
jdeps -s app.jar
```
- **Output:** Liệt kê các module mà `app.jar` phụ thuộc.
- **Xử lý Cyclic Dependencies:**  
  Nếu phát hiện dependency vòng lặp, bạn cần:
    - Tách logic gây vòng lặp vào module trung gian.
    - Đảm bảo không có hai module nào phụ thuộc lẫn nhau.

---

### **Services in a Modular Application**

#### **1. Components of Services**
**Service** trong Java module bao gồm các thành phần sau:
- **Service Type:** Interface hoặc abstract class đại diện cho service.
- **Provider:** Lớp thực thi service.
- **Consumer:** Module sử dụng service.
- **Directives:**
    - `provides ... with`: Khai báo provider thực thi service.
    - `uses`: Khai báo module sử dụng service.

Ví dụ:  
Tạo một service `GreetingService`:
1. **Service Interface (Service Type):**
   ```java
   public interface GreetingService {
       String greet(String name);
   }
   ```

2. **Provider Implementation:**
   ```java
   public class EnglishGreeting implements GreetingService {
       public String greet(String name) {
           return "Hello, " + name;
       }
   }
   ```

3. **Module Descriptor for Provider Module:**
   ```java
   module com.example.greetings {
       exports com.example.greetings;
       provides com.example.greetings.GreetingService 
           with com.example.greetings.EnglishGreeting;
   }
   ```

4. **Module Descriptor for Consumer Module:**
   ```java
   module com.example.consumer {
       requires com.example.greetings;
       uses com.example.greetings.GreetingService;
   }
   ```

---

#### **2. Loading Services with ServiceLoader**
`ServiceLoader` là công cụ để tải các service.

Ví dụ:  
Consumer sử dụng `ServiceLoader` để tải service `GreetingService`:
```java
import java.util.ServiceLoader;
import com.example.greetings.GreetingService;

public class Main {
    public static void main(String[] args) {
        ServiceLoader<GreetingService> loader = ServiceLoader.load(GreetingService.class);
        for (GreetingService service : loader) {
            System.out.println(service.greet("Alice"));
        }
    }
}
```

---

#### **3. Checking Dependencies**
Phân tích phụ thuộc giữa consumer và provider module:
- **Consumer Module:**
    - Phải khai báo `uses` để sử dụng service.
- **Provider Module:**
    - Phải khai báo `provides ... with` để cung cấp service.
- **jdeps:** Có thể được dùng để xác minh dependencies.

---

### **Tóm tắt**
1. **Migration to Modular Applications:**
    - Sử dụng `module-info.java` để chia nhỏ ứng dụng thành các module.
    - Dùng `jdeps` để phân tích dependencies và xử lý các vòng lặp.

2. **Services in Modular Applications:**
    - Thiết kế services với các thành phần: `Service Type`, `Provider`, và `Consumer`.
    - Sử dụng `ServiceLoader` để tải service.

---

### **Câu hỏi mẫu trong OCP Java 11**
1. Điều gì xảy ra nếu không khai báo `uses` trong consumer module?
    - **A:** Compiler báo lỗi
    - **B:** Runtime không thể tìm thấy service
    - **C:** Runtime sẽ dùng service mặc định
    - **D:** Không có lỗi và service được tải bình thường

   **Đáp án:** B

2. Câu lệnh nào phân tích phụ thuộc của file JAR?
    - **A:** `java --list`
    - **B:** `javap`
    - **C:** `jdeps`
    - **D:** `jar`

   **Đáp án:** C