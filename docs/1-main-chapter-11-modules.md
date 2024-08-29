**Chapter 11: Modules** trong chương trình OCP Java 11 giới thiệu về hệ thống module, một trong những tính năng mới của Java được giới thiệu từ Java 9. Nó cung cấp cách để tổ chức mã nguồn và thư viện thành các module, giúp cải thiện khả năng bảo trì và quản lý các ứng dụng lớn. Dưới đây là các core-concept trong chủ đề này cùng với các ví dụ minh họa.

### 1. Understanding Modules
#### a. **Describe the Modular JDK**
- **Modular JDK:** Từ Java 9 trở đi, JDK được cấu trúc thành các module riêng biệt. Thay vì chỉ có một JDK lớn, các phần khác nhau của JDK được chia thành các module nhỏ hơn, giúp người dùng chỉ cần sử dụng những module cần thiết, giảm kích thước và tăng hiệu suất ứng dụng.
  
- **Core Modules:** JDK cung cấp các module cốt lõi như `java.base`, `java.logging`, `java.sql`, v.v. Tất cả các ứng dụng Java đều tự động phụ thuộc vào `java.base`, module này chứa các phần cốt lõi của ngôn ngữ Java như `java.lang`, `java.util`, và `java.io`.

**Ví dụ:**
```text
JDK modules:
- java.base (automatically required by all modules)
- java.sql (contains classes for JDBC API)
- java.xml (contains classes for XML processing)
```

#### b. **Declare Modules and Enable Access Between Modules**
- **Module Declaration:** Module được khai báo trong một file `module-info.java`. File này xác định tên của module, các module mà nó phụ thuộc (`requires`), và các gói mà nó xuất ra (`exports`) để các module khác có thể sử dụng.

- **requires**: Từ khóa này cho biết module hiện tại phụ thuộc vào module khác.
- **exports**: Từ khóa này cho phép các lớp trong gói được chỉ định có thể được truy cập từ các module khác.

**Ví dụ:**
Giả sử chúng ta có hai module: `com.example.app` và `com.example.util`. 

**Module `com.example.util`:**
```java
// module-info.java in com.example.util
module com.example.util {
    exports com.example.util; // Exporting the package so other modules can access it
}
```
**Module `com.example.app`:**
```java
// module-info.java in com.example.app
module com.example.app {
    requires com.example.util; // This module requires com.example.util module
}
```

**Package com.example.util:**
```java
// In com.example.util package
package com.example.util;

public class UtilClass {
    public static void printMessage(String message) {
        System.out.println("Message: " + message);
    }
}
```

**Package com.example.app:**
```java
// In com.example.app package
package com.example.app;

import com.example.util.UtilClass;

public class App {
    public static void main(String[] args) {
        UtilClass.printMessage("Hello from Modules!"); // Accessing the exported class from com.example.util
    }
}
```

**Explanation:** Ở đây, `com.example.util` export gói `com.example.util` để các module khác có thể truy cập vào nó. `com.example.app` yêu cầu module `com.example.util` và sử dụng lớp `UtilClass` từ đó.

#### c. **Describe How a Modular Project is Compiled and Run**
- **Compiling Modules:** Khi biên dịch một dự án module, bạn cần chỉ định đường dẫn module (`--module-path`) để chỉ định nơi các module khác nằm. Bạn cũng cần sử dụng `javac` để biên dịch các module.

- **Running Modules:** Khi chạy một ứng dụng module, bạn sử dụng `java --module-path` để chỉ định nơi các module đã biên dịch nằm và `--module` để chỉ định module chính và lớp chính (main class).

**Ví dụ:**
```shell
# Compile the util module
javac -d out/util --module-source-path src --module com.example.util

# Compile the app module
javac -d out/app --module-source-path src --module com.example.app --module-path out/util

# Run the application
java --module-path out --module com.example.app/com.example.app.App
```

**Explanation:** Các bước này mô tả cách biên dịch và chạy một ứng dụng dựa trên module. Bạn cần phải chỉ rõ đường dẫn module để `javac` và `java` biết nơi tìm các module khác.

---

Những khái niệm này là nền tảng trong việc sử dụng modules trong Java, giúp tổ chức và quản lý các dự án lớn một cách hiệu quả hơn. Các ví dụ minh họa cho thấy cách khai báo và sử dụng modules, cũng như cách biên dịch và chạy chúng trong một dự án Java.